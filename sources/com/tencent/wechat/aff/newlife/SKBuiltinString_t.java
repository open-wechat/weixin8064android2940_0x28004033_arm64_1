package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class SKBuiltinString_t extends f {
    private static final SKBuiltinString_t DEFAULT_INSTANCE = new SKBuiltinString_t();
    public String String = "";

    public static SKBuiltinString_t create() {
        return new SKBuiltinString_t();
    }

    public static SKBuiltinString_t getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SKBuiltinString_t newBuilder() {
        return new SKBuiltinString_t();
    }

    public SKBuiltinString_t build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SKBuiltinString_t) && oy0.f.a(this.String, ((SKBuiltinString_t) fVar).String);
    }

    public String getString() {
        return this.String;
    }

    public SKBuiltinString_t mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SKBuiltinString_t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.String;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.String;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
            }
            return 0;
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
        if (iIntValue != 1) {
            return -1;
        }
        this.String = aVar3.k(iIntValue);
        return 0;
    }

    public SKBuiltinString_t setString(String str) {
        this.String = str;
        return this;
    }

    public SKBuiltinString_t mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SKBuiltinString_t parseFrom(byte[] bArr) {
        return (SKBuiltinString_t) super.parseFrom(bArr);
    }
}
