package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class SKBuiltinInt64_t extends f {
    private static final SKBuiltinInt64_t DEFAULT_INSTANCE = new SKBuiltinInt64_t();
    public long llVal = 0;

    public static SKBuiltinInt64_t create() {
        return new SKBuiltinInt64_t();
    }

    public static SKBuiltinInt64_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinInt64_t newBuilder() {
        return new SKBuiltinInt64_t();
    }

    public SKBuiltinInt64_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SKBuiltinInt64_t) && oy0.f.a(Long.valueOf(this.llVal), Long.valueOf(((SKBuiltinInt64_t) fVar).llVal));
    }

    public long getLlVal() {
        return this.llVal;
    }

    public SKBuiltinInt64_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinInt64_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).h(1, this.llVal);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.llVal) + 0;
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
        this.llVal = aVar2.i(iIntValue);
        return 0;
    }

    public SKBuiltinInt64_t setLlVal(long j16) {
        this.llVal = j16;
        return this;
    }

    public SKBuiltinInt64_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinInt64_t parseFrom(byte[] bArr) {
        return (SKBuiltinInt64_t) super.parseFrom(bArr);
    }
}
