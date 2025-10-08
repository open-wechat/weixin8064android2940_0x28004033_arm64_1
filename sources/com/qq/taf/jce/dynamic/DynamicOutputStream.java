package com.qq.taf.jce.dynamic;

import com.qq.taf.jce.JceDecodeException;
import com.qq.taf.jce.JceOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DynamicOutputStream extends JceOutputStream {
    public DynamicOutputStream(ByteBuffer byteBuffer) {
        super(byteBuffer);
    }

    public void write(JceField jceField) throws UnsupportedEncodingException {
        int tag = jceField.getTag();
        int i16 = 0;
        if (jceField instanceof ZeroField) {
            write(0, tag);
            return;
        }
        if (jceField instanceof IntField) {
            write(((IntField) jceField).get(), tag);
            return;
        }
        if (jceField instanceof ShortField) {
            write(((ShortField) jceField).get(), tag);
            return;
        }
        if (jceField instanceof ByteField) {
            write(((ByteField) jceField).get(), tag);
            return;
        }
        if (jceField instanceof StringField) {
            write(((StringField) jceField).get(), tag);
            return;
        }
        if (jceField instanceof ByteArrayField) {
            write(((ByteArrayField) jceField).get(), tag);
            return;
        }
        if (jceField instanceof ListField) {
            ListField listField = (ListField) jceField;
            reserve(8);
            writeHead((byte) 9, tag);
            write(listField.size(), 0);
            JceField[] jceFieldArr = listField.get();
            int length = jceFieldArr.length;
            while (i16 < length) {
                write(jceFieldArr[i16]);
                i16++;
            }
            return;
        }
        if (jceField instanceof MapField) {
            MapField mapField = (MapField) jceField;
            reserve(8);
            writeHead((byte) 8, tag);
            int size = mapField.size();
            write(size, 0);
            while (i16 < size) {
                write(mapField.getKey(i16));
                write(mapField.getValue(i16));
                i16++;
            }
            return;
        }
        if (!(jceField instanceof StructField)) {
            if (jceField instanceof LongField) {
                write(((LongField) jceField).get(), tag);
                return;
            } else if (jceField instanceof FloatField) {
                write(((FloatField) jceField).get(), tag);
                return;
            } else {
                if (!(jceField instanceof DoubleField)) {
                    throw new JceDecodeException("unknow JceField type: ".concat(jceField.getClass().getName()));
                }
                write(((DoubleField) jceField).get(), tag);
                return;
            }
        }
        reserve(2);
        writeHead((byte) 10, tag);
        JceField[] jceFieldArr2 = ((StructField) jceField).get();
        for (JceField jceField2 : jceFieldArr2) {
            write(jceField2);
        }
        reserve(2);
        writeHead((byte) 11, 0);
    }

    public DynamicOutputStream(int i16) {
        super(i16);
    }

    public DynamicOutputStream() {
    }
}
