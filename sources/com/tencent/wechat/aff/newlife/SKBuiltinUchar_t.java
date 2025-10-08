package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class SKBuiltinUchar_t extends f {
    private static final SKBuiltinUchar_t DEFAULT_INSTANCE = new SKBuiltinUchar_t();
    public int uiVal = 0;

    public static SKBuiltinUchar_t create() {
        return new SKBuiltinUchar_t();
    }

    public static SKBuiltinUchar_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinUchar_t newBuilder() {
        return new SKBuiltinUchar_t();
    }

    public SKBuiltinUchar_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SKBuiltinUchar_t) && oy0.f.a(Integer.valueOf(this.uiVal), Integer.valueOf(((SKBuiltinUchar_t) fVar).uiVal));
    }

    public int getUiVal() {
        return this.uiVal;
    }

    public SKBuiltinUchar_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinUchar_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).e(1, this.uiVal);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.uiVal) + 0;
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
        this.uiVal = aVar2.g(iIntValue);
        return 0;
    }

    public SKBuiltinUchar_t setUiVal(int i16) {
        this.uiVal = i16;
        return this;
    }

    public SKBuiltinUchar_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinUchar_t parseFrom(byte[] bArr) {
        return (SKBuiltinUchar_t) super.parseFrom(bArr);
    }
}
