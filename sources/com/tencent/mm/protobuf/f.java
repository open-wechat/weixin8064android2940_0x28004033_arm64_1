package com.tencent.mm.protobuf;

import java.io.IOException;

/* loaded from: classes7.dex */
public class f {
    protected static final int OPCODE_COMPUTESIZE = 1;
    protected static final int OPCODE_PARSEFROM = 2;
    protected static final int OPCODE_POPULATEBUILDERWITHFIELD = 3;
    protected static final int OPCODE_WRITEFIELDS = 0;
    protected static il5.b unknownTagHandler = new il5.a();
    protected boolean __includeUnKnownField = false;
    protected byte[] __initialProtobufBytes;

    public static int getNextFieldNumber(hl5.a aVar) {
        return aVar.a();
    }

    public static <T extends f> T mmPbUnSerialize(T t16, byte[] bArr) {
        try {
            return (T) t16.newInstance().parseFrom(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean compareContent(f fVar) {
        return equals(fVar);
    }

    public int computeSize() {
        try {
            return op(1, new Object[0]);
        } catch (Exception unused) {
            return 0;
        }
    }

    public f fromJson(String str) {
        return this;
    }

    @Deprecated
    public byte[] getData() {
        return this.__initialProtobufBytes;
    }

    public boolean includeUnKnownField() {
        return this.__includeUnKnownField;
    }

    public byte[] initialProtobufBytes() {
        return this.__initialProtobufBytes;
    }

    public f newInstance() {
        return null;
    }

    public int op(int i16, Object... objArr) {
        throw new Error("Cannot use this method");
    }

    public f parseFrom(byte[] bArr) {
        this.__initialProtobufBytes = bArr;
        op(2, bArr);
        return this;
    }

    public boolean populateBuilderWithField(hl5.a aVar, f fVar, int i16) {
        int iOp = op(3, aVar, fVar, Integer.valueOf(i16));
        boolean z16 = true;
        boolean z17 = iOp == 0;
        if (!this.__includeUnKnownField && z17) {
            z16 = false;
        }
        this.__includeUnKnownField = z16;
        return z17;
    }

    public byte[] toByteArray() {
        validate();
        byte[] bArr = new byte[computeSize()];
        ll5.a aVar = new ll5.a(bArr);
        writeFields(aVar);
        kl5.a aVar2 = aVar.f298714a;
        int i16 = aVar2.f291341b;
        int i17 = aVar2.f291342c;
        if (i16 - i17 == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[i17];
        System.arraycopy(bArr, 0, bArr2, 0, i17);
        return bArr2;
    }

    public byte[] toByteArrayOrNull() {
        try {
            return toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    public Object toJSON() {
        return "";
    }

    public f validate() {
        return this;
    }

    public void writeFields(ll5.a aVar) {
        op(0, aVar);
    }
}
