package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkEchoRequest extends f {
    private static final IlinkEchoRequest DEFAULT_INSTANCE = new IlinkEchoRequest();
    private String body;
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkEchoRequest create() {
        return new IlinkEchoRequest();
    }

    public static IlinkEchoRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkEchoRequest newBuilder() {
        return new IlinkEchoRequest();
    }

    public IlinkEchoRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkEchoRequest) && oy0.f.a(this.body, ((IlinkEchoRequest) fVar).body);
    }

    public String getBody() {
        return this.hasSetFields[1] ? this.body : "";
    }

    public boolean hasBody() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public IlinkEchoRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkEchoRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.body;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.body;
            if (str2 == null || !this.hasSetFields[1]) {
                return 0;
            }
            return 0 + gl5.a.j(1, str2);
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
        this.body = aVar3.k(iIntValue);
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkEchoRequest setBody(String str) {
        this.body = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkEchoRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkEchoRequest parseFrom(byte[] bArr) {
        return (IlinkEchoRequest) super.parseFrom(bArr);
    }
}
