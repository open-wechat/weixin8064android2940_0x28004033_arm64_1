package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class SKBuiltinDouble64_t extends f {
    private static final SKBuiltinDouble64_t DEFAULT_INSTANCE = new SKBuiltinDouble64_t();
    public double dVal = 0.0d;

    public static SKBuiltinDouble64_t create() {
        return new SKBuiltinDouble64_t();
    }

    public static SKBuiltinDouble64_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinDouble64_t newBuilder() {
        return new SKBuiltinDouble64_t();
    }

    public SKBuiltinDouble64_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SKBuiltinDouble64_t) && oy0.f.a(Double.valueOf(this.dVal), Double.valueOf(((SKBuiltinDouble64_t) fVar).dVal));
    }

    public double getDVal() {
        return this.dVal;
    }

    public SKBuiltinDouble64_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinDouble64_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).c(1, this.dVal);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.c(1, this.dVal) + 0;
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
        this.dVal = aVar2.e(iIntValue);
        return 0;
    }

    public SKBuiltinDouble64_t setDVal(double d16) {
        this.dVal = d16;
        return this;
    }

    public SKBuiltinDouble64_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinDouble64_t parseFrom(byte[] bArr) {
        return (SKBuiltinDouble64_t) super.parseFrom(bArr);
    }
}
