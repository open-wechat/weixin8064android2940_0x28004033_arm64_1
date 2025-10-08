package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkDeviceLoginResponse extends f {
    private static final IlinkDeviceLoginResponse DEFAULT_INSTANCE = new IlinkDeviceLoginResponse();
    private final boolean[] hasSetFields = new boolean[5];
    private String ilink_id;
    private String ilink_sn;
    private String ilink_token;
    private g session;

    public static IlinkDeviceLoginResponse create() {
        return new IlinkDeviceLoginResponse();
    }

    public static IlinkDeviceLoginResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkDeviceLoginResponse newBuilder() {
        return new IlinkDeviceLoginResponse();
    }

    public IlinkDeviceLoginResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkDeviceLoginResponse)) {
            return false;
        }
        IlinkDeviceLoginResponse ilinkDeviceLoginResponse = (IlinkDeviceLoginResponse) fVar;
        return oy0.f.a(this.ilink_sn, ilinkDeviceLoginResponse.ilink_sn) && oy0.f.a(this.ilink_id, ilinkDeviceLoginResponse.ilink_id) && oy0.f.a(this.ilink_token, ilinkDeviceLoginResponse.ilink_token) && oy0.f.a(this.session, ilinkDeviceLoginResponse.session);
    }

    public String getIlinkId() {
        return this.hasSetFields[2] ? this.ilink_id : "";
    }

    public String getIlinkSn() {
        return this.hasSetFields[1] ? this.ilink_sn : "";
    }

    public String getIlinkToken() {
        return this.hasSetFields[3] ? this.ilink_token : "";
    }

    public g getSession() {
        return this.hasSetFields[4] ? this.session : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkId() {
        return hasFieldNumber(2);
    }

    public boolean hasIlinkSn() {
        return hasFieldNumber(1);
    }

    public boolean hasIlinkToken() {
        return hasFieldNumber(3);
    }

    public boolean hasSession() {
        return hasFieldNumber(4);
    }

    public IlinkDeviceLoginResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkDeviceLoginResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.ilink_sn;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            String str2 = this.ilink_id;
            if (str2 != null && this.hasSetFields[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.ilink_token;
            if (str3 != null && this.hasSetFields[3]) {
                aVar.j(3, str3);
            }
            g gVar = this.session;
            if (gVar != null && this.hasSetFields[4]) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.ilink_sn;
            if (str4 != null && this.hasSetFields[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.ilink_id;
            if (str5 != null && this.hasSetFields[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.ilink_token;
            if (str6 != null && this.hasSetFields[3]) {
                iJ += gl5.a.j(3, str6);
            }
            g gVar2 = this.session;
            return (gVar2 == null || !this.hasSetFields[4]) ? iJ : iJ + gl5.a.b(4, gVar2);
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
            this.ilink_sn = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.ilink_id = aVar3.k(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.ilink_token = aVar3.k(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.session = aVar3.d(iIntValue);
        this.hasSetFields[4] = true;
        return 0;
    }

    public IlinkDeviceLoginResponse setIlinkId(String str) {
        this.ilink_id = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkDeviceLoginResponse setIlinkSn(String str) {
        this.ilink_sn = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkDeviceLoginResponse setIlinkToken(String str) {
        this.ilink_token = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkDeviceLoginResponse setSession(g gVar) {
        this.session = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkDeviceLoginResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkDeviceLoginResponse parseFrom(byte[] bArr) {
        return (IlinkDeviceLoginResponse) super.parseFrom(bArr);
    }
}
