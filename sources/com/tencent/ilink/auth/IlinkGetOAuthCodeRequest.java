package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkGetOAuthCodeRequest extends f {
    private static final IlinkGetOAuthCodeRequest DEFAULT_INSTANCE = new IlinkGetOAuthCodeRequest();
    private final boolean[] hasSetFields = new boolean[2];
    private String ilink_appid;

    public static IlinkGetOAuthCodeRequest create() {
        return new IlinkGetOAuthCodeRequest();
    }

    public static IlinkGetOAuthCodeRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkGetOAuthCodeRequest newBuilder() {
        return new IlinkGetOAuthCodeRequest();
    }

    public IlinkGetOAuthCodeRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkGetOAuthCodeRequest) && oy0.f.a(this.ilink_appid, ((IlinkGetOAuthCodeRequest) fVar).ilink_appid);
    }

    public String getIlinkAppid() {
        return this.hasSetFields[1] ? this.ilink_appid : "";
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkAppid() {
        return hasFieldNumber(1);
    }

    public IlinkGetOAuthCodeRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkGetOAuthCodeRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.ilink_appid;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.ilink_appid;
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
        this.ilink_appid = aVar3.k(iIntValue);
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkGetOAuthCodeRequest setIlinkAppid(String str) {
        this.ilink_appid = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkGetOAuthCodeRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkGetOAuthCodeRequest parseFrom(byte[] bArr) {
        return (IlinkGetOAuthCodeRequest) super.parseFrom(bArr);
    }
}
