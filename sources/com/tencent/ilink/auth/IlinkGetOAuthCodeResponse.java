package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkGetOAuthCodeResponse extends f {
    private static final IlinkGetOAuthCodeResponse DEFAULT_INSTANCE = new IlinkGetOAuthCodeResponse();
    private final boolean[] hasSetFields = new boolean[2];
    private g oauth_code;

    public static IlinkGetOAuthCodeResponse create() {
        return new IlinkGetOAuthCodeResponse();
    }

    public static IlinkGetOAuthCodeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkGetOAuthCodeResponse newBuilder() {
        return new IlinkGetOAuthCodeResponse();
    }

    public IlinkGetOAuthCodeResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkGetOAuthCodeResponse) && oy0.f.a(this.oauth_code, ((IlinkGetOAuthCodeResponse) fVar).oauth_code);
    }

    public g getOauthCode() {
        return this.hasSetFields[1] ? this.oauth_code : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasOauthCode() {
        return hasFieldNumber(1);
    }

    public IlinkGetOAuthCodeResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkGetOAuthCodeResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.oauth_code;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.oauth_code;
            if (gVar2 == null || !this.hasSetFields[1]) {
                return 0;
            }
            return 0 + gl5.a.b(1, gVar2);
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
        this.oauth_code = aVar3.d(iIntValue);
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkGetOAuthCodeResponse setOauthCode(g gVar) {
        this.oauth_code = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkGetOAuthCodeResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkGetOAuthCodeResponse parseFrom(byte[] bArr) {
        return (IlinkGetOAuthCodeResponse) super.parseFrom(bArr);
    }
}
