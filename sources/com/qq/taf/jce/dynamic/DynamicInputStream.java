package com.qq.taf.jce.dynamic;

import com.qq.taf.jce.JceDecodeException;
import com.qq.taf.jce.JceInputStream;
import java.io.UnsupportedEncodingException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class DynamicInputStream {

    /* renamed from: bs, reason: collision with root package name */
    private ByteBuffer f27436bs;
    private String sServerEncoding = "GBK";

    public DynamicInputStream(ByteBuffer byteBuffer) {
        this.f27436bs = byteBuffer;
    }

    private JceField readString(JceInputStream.HeadData headData, int i16) {
        String str;
        byte[] bArr = new byte[i16];
        this.f27436bs.get(bArr);
        try {
            str = new String(bArr, this.sServerEncoding);
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        return JceField.create(str, headData.tag);
    }

    public JceField read() {
        try {
            JceInputStream.HeadData headData = new JceInputStream.HeadData();
            JceInputStream.readHead(headData, this.f27436bs);
            int i16 = 0;
            switch (headData.type) {
                case 0:
                    return JceField.create(this.f27436bs.get(), headData.tag);
                case 1:
                    return JceField.create(this.f27436bs.getShort(), headData.tag);
                case 2:
                    return JceField.create(this.f27436bs.getInt(), headData.tag);
                case 3:
                    return JceField.create(this.f27436bs.getLong(), headData.tag);
                case 4:
                    return JceField.create(this.f27436bs.getFloat(), headData.tag);
                case 5:
                    return JceField.create(this.f27436bs.getDouble(), headData.tag);
                case 6:
                    int i17 = this.f27436bs.get();
                    if (i17 < 0) {
                        i17 += 256;
                    }
                    return readString(headData, i17);
                case 7:
                    return readString(headData, this.f27436bs.getInt());
                case 8:
                    int iIntValue = ((NumberField) read()).intValue();
                    JceField[] jceFieldArr = new JceField[iIntValue];
                    JceField[] jceFieldArr2 = new JceField[iIntValue];
                    while (i16 < iIntValue) {
                        jceFieldArr[i16] = read();
                        jceFieldArr2[i16] = read();
                        i16++;
                    }
                    return JceField.createMap(jceFieldArr, jceFieldArr2, headData.tag);
                case 9:
                    int iIntValue2 = ((NumberField) read()).intValue();
                    JceField[] jceFieldArr3 = new JceField[iIntValue2];
                    while (i16 < iIntValue2) {
                        jceFieldArr3[i16] = read();
                        i16++;
                    }
                    return JceField.createList(jceFieldArr3, headData.tag);
                case 10:
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        JceField jceField = read();
                        if (jceField == null) {
                            return JceField.createStruct((JceField[]) arrayList.toArray(new JceField[0]), headData.tag);
                        }
                        arrayList.add(jceField);
                    }
                case 11:
                default:
                    return null;
                case 12:
                    return JceField.createZero(headData.tag);
                case 13:
                    int i18 = headData.tag;
                    JceInputStream.readHead(headData, this.f27436bs);
                    if (headData.type == 0) {
                        byte[] bArr = new byte[((NumberField) read()).intValue()];
                        this.f27436bs.get(bArr);
                        return JceField.create(bArr, i18);
                    }
                    throw new JceDecodeException("type mismatch, simple_list only support byte, tag: " + i18 + ", type: " + ((int) headData.type));
            }
        } catch (BufferUnderflowException unused) {
            return null;
        }
    }

    public int setServerEncoding(String str) {
        this.sServerEncoding = str;
        return 0;
    }

    public DynamicInputStream(byte[] bArr) {
        this.f27436bs = ByteBuffer.wrap(bArr);
    }
}
