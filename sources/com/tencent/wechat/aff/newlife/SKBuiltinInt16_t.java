package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class SKBuiltinInt16_t extends f {
    private static final SKBuiltinInt16_t DEFAULT_INSTANCE = new SKBuiltinInt16_t();
    public int iVal = 0;

    public static SKBuiltinInt16_t create() {
        return new SKBuiltinInt16_t();
    }

    public static SKBuiltinInt16_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinInt16_t newBuilder() {
        return new SKBuiltinInt16_t();
    }

    public SKBuiltinInt16_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SKBuiltinInt16_t) && oy0.f.a(Integer.valueOf(this.iVal), Integer.valueOf(((SKBuiltinInt16_t) fVar).iVal));
    }

    public int getIVal() {
        return this.iVal;
    }

    public SKBuiltinInt16_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinInt16_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).e(1, this.iVal);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.iVal) + 0;
        }
        if (i16 == 2) {
            hl5.a aVar = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        this.iVal = aVar2.g(iIntValue);
        return 0;
    }

    public SKBuiltinInt16_t setIVal(int i16) {
        this.iVal = i16;
        return this;
    }

    public SKBuiltinInt16_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinInt16_t parseFrom(byte[] bArr) {
        return (SKBuiltinInt16_t) super.parseFrom(bArr);
    }
}
