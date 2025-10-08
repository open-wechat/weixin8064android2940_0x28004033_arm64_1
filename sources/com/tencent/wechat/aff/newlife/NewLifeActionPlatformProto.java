package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class NewLifeActionPlatformProto extends f {
    private static final NewLifeActionPlatformProto DEFAULT_INSTANCE = new NewLifeActionPlatformProto();
    public g byteArray = g.f181695b;

    public static NewLifeActionPlatformProto create() {
        return new NewLifeActionPlatformProto();
    }

    public static NewLifeActionPlatformProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static NewLifeActionPlatformProto newBuilder() {
        return new NewLifeActionPlatformProto();
    }

    public NewLifeActionPlatformProto build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof NewLifeActionPlatformProto) && oy0.f.a(this.byteArray, ((NewLifeActionPlatformProto) fVar).byteArray);
    }

    public g getByteArray() {
        return this.byteArray;
    }

    public NewLifeActionPlatformProto mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new NewLifeActionPlatformProto();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.byteArray;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.byteArray;
            if (gVar2 != null) {
                return 0 + gl5.a.b(1, gVar2);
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
        this.byteArray = aVar3.d(iIntValue);
        return 0;
    }

    public NewLifeActionPlatformProto setByteArray(g gVar) {
        this.byteArray = gVar;
        return this;
    }

    public NewLifeActionPlatformProto mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public NewLifeActionPlatformProto parseFrom(byte[] bArr) {
        return (NewLifeActionPlatformProto) super.parseFrom(bArr);
    }
}
