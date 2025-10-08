package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class SKBuiltinBuffer_t extends f {
    private static final SKBuiltinBuffer_t DEFAULT_INSTANCE = new SKBuiltinBuffer_t();
    public int iLen = 0;
    public g Buffer = g.f181695b;

    public static SKBuiltinBuffer_t create() {
        return new SKBuiltinBuffer_t();
    }

    public static SKBuiltinBuffer_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinBuffer_t newBuilder() {
        return new SKBuiltinBuffer_t();
    }

    public SKBuiltinBuffer_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof SKBuiltinBuffer_t)) {
            return false;
        }
        SKBuiltinBuffer_t sKBuiltinBuffer_t = (SKBuiltinBuffer_t) fVar;
        return oy0.f.a(Integer.valueOf(this.iLen), Integer.valueOf(sKBuiltinBuffer_t.iLen)) && oy0.f.a(this.Buffer, sKBuiltinBuffer_t.Buffer);
    }

    public g getBuffer() {
        return this.Buffer;
    }

    public int getILen() {
        return this.iLen;
    }

    public SKBuiltinBuffer_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinBuffer_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.iLen);
            g gVar = this.Buffer;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.iLen) + 0;
            g gVar2 = this.Buffer;
            return gVar2 != null ? iE + gl5.a.b(2, gVar2) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.iLen = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.Buffer = aVar3.d(iIntValue);
        return 0;
    }

    public SKBuiltinBuffer_t setBuffer(g gVar) {
        this.Buffer = gVar;
        return this;
    }

    public SKBuiltinBuffer_t setILen(int i16) {
        this.iLen = i16;
        return this;
    }

    public SKBuiltinBuffer_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinBuffer_t parseFrom(byte[] bArr) {
        return (SKBuiltinBuffer_t) super.parseFrom(bArr);
    }
}
