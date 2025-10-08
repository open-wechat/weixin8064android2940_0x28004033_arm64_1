package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class SKBuiltinFloat32_t extends f {
    private static final SKBuiltinFloat32_t DEFAULT_INSTANCE = new SKBuiltinFloat32_t();
    public float fVal = 0.0f;

    public static SKBuiltinFloat32_t create() {
        return new SKBuiltinFloat32_t();
    }

    public static SKBuiltinFloat32_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinFloat32_t newBuilder() {
        return new SKBuiltinFloat32_t();
    }

    public SKBuiltinFloat32_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SKBuiltinFloat32_t) && oy0.f.a(Float.valueOf(this.fVal), Float.valueOf(((SKBuiltinFloat32_t) fVar).fVal));
    }

    public float getFVal() {
        return this.fVal;
    }

    public SKBuiltinFloat32_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinFloat32_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).d(1, this.fVal);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.fVal) + 0;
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
        this.fVal = aVar2.f(iIntValue);
        return 0;
    }

    public SKBuiltinFloat32_t setFVal(float f16) {
        this.fVal = f16;
        return this;
    }

    public SKBuiltinFloat32_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinFloat32_t parseFrom(byte[] bArr) {
        return (SKBuiltinFloat32_t) super.parseFrom(bArr);
    }
}
