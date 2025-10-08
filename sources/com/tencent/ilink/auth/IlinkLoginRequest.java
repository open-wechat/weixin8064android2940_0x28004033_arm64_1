package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkLoginRequest extends f {
    private static final IlinkLoginRequest DEFAULT_INSTANCE = new IlinkLoginRequest();
    private g auth_code;
    private g business_req_buffer;
    private String client_info;
    private int custom_auth_scene;
    private final boolean[] hasSetFields = new boolean[10];
    private g lkid;
    private int retry_count;
    private g security_info;
    private int timeout_ms;
    private g vendorid;

    public static IlinkLoginRequest create() {
        return new IlinkLoginRequest();
    }

    public static IlinkLoginRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkLoginRequest newBuilder() {
        return new IlinkLoginRequest();
    }

    public IlinkLoginRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkLoginRequest)) {
            return false;
        }
        IlinkLoginRequest ilinkLoginRequest = (IlinkLoginRequest) fVar;
        return oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(ilinkLoginRequest.timeout_ms)) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(ilinkLoginRequest.retry_count)) && oy0.f.a(this.auth_code, ilinkLoginRequest.auth_code) && oy0.f.a(this.vendorid, ilinkLoginRequest.vendorid) && oy0.f.a(this.lkid, ilinkLoginRequest.lkid) && oy0.f.a(this.security_info, ilinkLoginRequest.security_info) && oy0.f.a(this.client_info, ilinkLoginRequest.client_info) && oy0.f.a(this.business_req_buffer, ilinkLoginRequest.business_req_buffer) && oy0.f.a(Integer.valueOf(this.custom_auth_scene), Integer.valueOf(ilinkLoginRequest.custom_auth_scene));
    }

    public g getAuthCode() {
        return this.hasSetFields[3] ? this.auth_code : g.f181695b;
    }

    public g getBusinessReqBuffer() {
        return this.hasSetFields[8] ? this.business_req_buffer : g.f181695b;
    }

    public String getClientInfo() {
        return this.hasSetFields[7] ? this.client_info : "";
    }

    public int getCustomAuthScene() {
        return this.custom_auth_scene;
    }

    public g getLkid() {
        return this.hasSetFields[5] ? this.lkid : g.f181695b;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public g getSecurityInfo() {
        return this.hasSetFields[6] ? this.security_info : g.f181695b;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public g getVendorid() {
        return this.hasSetFields[4] ? this.vendorid : g.f181695b;
    }

    public boolean hasAuthCode() {
        return hasFieldNumber(3);
    }

    public boolean hasBusinessReqBuffer() {
        return hasFieldNumber(8);
    }

    public boolean hasClientInfo() {
        return hasFieldNumber(7);
    }

    public boolean hasCustomAuthScene() {
        return hasFieldNumber(9);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLkid() {
        return hasFieldNumber(5);
    }

    public boolean hasRetryCount() {
        return hasFieldNumber(2);
    }

    public boolean hasSecurityInfo() {
        return hasFieldNumber(6);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(1);
    }

    public boolean hasVendorid() {
        return hasFieldNumber(4);
    }

    public IlinkLoginRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkLoginRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.timeout_ms);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.retry_count);
            }
            g gVar = this.auth_code;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            g gVar2 = this.vendorid;
            if (gVar2 != null && this.hasSetFields[4]) {
                aVar.b(4, gVar2);
            }
            g gVar3 = this.lkid;
            if (gVar3 != null && this.hasSetFields[5]) {
                aVar.b(5, gVar3);
            }
            g gVar4 = this.security_info;
            if (gVar4 != null && this.hasSetFields[6]) {
                aVar.b(6, gVar4);
            }
            String str = this.client_info;
            if (str != null && this.hasSetFields[7]) {
                aVar.j(7, str);
            }
            g gVar5 = this.business_req_buffer;
            if (gVar5 != null && this.hasSetFields[8]) {
                aVar.b(8, gVar5);
            }
            if (this.hasSetFields[9]) {
                aVar.e(9, this.custom_auth_scene);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.timeout_ms) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.retry_count);
            }
            g gVar6 = this.auth_code;
            if (gVar6 != null && this.hasSetFields[3]) {
                iE += gl5.a.b(3, gVar6);
            }
            g gVar7 = this.vendorid;
            if (gVar7 != null && this.hasSetFields[4]) {
                iE += gl5.a.b(4, gVar7);
            }
            g gVar8 = this.lkid;
            if (gVar8 != null && this.hasSetFields[5]) {
                iE += gl5.a.b(5, gVar8);
            }
            g gVar9 = this.security_info;
            if (gVar9 != null && this.hasSetFields[6]) {
                iE += gl5.a.b(6, gVar9);
            }
            String str2 = this.client_info;
            if (str2 != null && this.hasSetFields[7]) {
                iE += gl5.a.j(7, str2);
            }
            g gVar10 = this.business_req_buffer;
            if (gVar10 != null && this.hasSetFields[8]) {
                iE += gl5.a.b(8, gVar10);
            }
            return this.hasSetFields[9] ? iE + gl5.a.e(9, this.custom_auth_scene) : iE;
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
        switch (iIntValue) {
            case 1:
                this.timeout_ms = aVar3.g(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.retry_count = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.auth_code = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.vendorid = aVar3.d(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.lkid = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.security_info = aVar3.d(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.client_info = aVar3.k(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.business_req_buffer = aVar3.d(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.custom_auth_scene = aVar3.g(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkLoginRequest setAuthCode(g gVar) {
        this.auth_code = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkLoginRequest setBusinessReqBuffer(g gVar) {
        this.business_req_buffer = gVar;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkLoginRequest setClientInfo(String str) {
        this.client_info = str;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkLoginRequest setCustomAuthScene(int i16) {
        this.custom_auth_scene = i16;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkLoginRequest setLkid(g gVar) {
        this.lkid = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkLoginRequest setRetryCount(int i16) {
        this.retry_count = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkLoginRequest setSecurityInfo(g gVar) {
        this.security_info = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkLoginRequest setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkLoginRequest setVendorid(g gVar) {
        this.vendorid = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkLoginRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkLoginRequest parseFrom(byte[] bArr) {
        return (IlinkLoginRequest) super.parseFrom(bArr);
    }
}
