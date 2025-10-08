package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkDeviceSessionInfo extends f {
    private static final IlinkDeviceSessionInfo DEFAULT_INSTANCE = new IlinkDeviceSessionInfo();
    private g autoauth_enc_key;
    private g client_random_key;
    private g cookie;
    private final boolean[] hasSetFields = new boolean[9];
    private g ilink_deviceid;
    private int ilink_productid;
    private g server_random_key;
    private g serverid;
    private long uin;

    public static IlinkDeviceSessionInfo create() {
        return new IlinkDeviceSessionInfo();
    }

    public static IlinkDeviceSessionInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkDeviceSessionInfo newBuilder() {
        return new IlinkDeviceSessionInfo();
    }

    public IlinkDeviceSessionInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkDeviceSessionInfo)) {
            return false;
        }
        IlinkDeviceSessionInfo ilinkDeviceSessionInfo = (IlinkDeviceSessionInfo) fVar;
        return oy0.f.a(this.client_random_key, ilinkDeviceSessionInfo.client_random_key) && oy0.f.a(this.server_random_key, ilinkDeviceSessionInfo.server_random_key) && oy0.f.a(this.autoauth_enc_key, ilinkDeviceSessionInfo.autoauth_enc_key) && oy0.f.a(this.serverid, ilinkDeviceSessionInfo.serverid) && oy0.f.a(this.cookie, ilinkDeviceSessionInfo.cookie) && oy0.f.a(Long.valueOf(this.uin), Long.valueOf(ilinkDeviceSessionInfo.uin)) && oy0.f.a(this.ilink_deviceid, ilinkDeviceSessionInfo.ilink_deviceid) && oy0.f.a(Integer.valueOf(this.ilink_productid), Integer.valueOf(ilinkDeviceSessionInfo.ilink_productid));
    }

    public g getAutoauthEncKey() {
        return this.hasSetFields[3] ? this.autoauth_enc_key : g.f181695b;
    }

    public g getClientRandomKey() {
        return this.hasSetFields[1] ? this.client_random_key : g.f181695b;
    }

    public g getCookie() {
        return this.hasSetFields[5] ? this.cookie : g.f181695b;
    }

    public g getIlinkDeviceid() {
        return this.hasSetFields[7] ? this.ilink_deviceid : g.f181695b;
    }

    public int getIlinkProductid() {
        return this.ilink_productid;
    }

    public g getServerRandomKey() {
        return this.hasSetFields[2] ? this.server_random_key : g.f181695b;
    }

    public g getServerid() {
        return this.hasSetFields[4] ? this.serverid : g.f181695b;
    }

    public long getUin() {
        return this.uin;
    }

    public boolean hasAutoauthEncKey() {
        return hasFieldNumber(3);
    }

    public boolean hasClientRandomKey() {
        return hasFieldNumber(1);
    }

    public boolean hasCookie() {
        return hasFieldNumber(5);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkDeviceid() {
        return hasFieldNumber(7);
    }

    public boolean hasIlinkProductid() {
        return hasFieldNumber(8);
    }

    public boolean hasServerRandomKey() {
        return hasFieldNumber(2);
    }

    public boolean hasServerid() {
        return hasFieldNumber(4);
    }

    public boolean hasUin() {
        return hasFieldNumber(6);
    }

    public IlinkDeviceSessionInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkDeviceSessionInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.client_random_key;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            g gVar2 = this.server_random_key;
            if (gVar2 != null && this.hasSetFields[2]) {
                aVar.b(2, gVar2);
            }
            g gVar3 = this.autoauth_enc_key;
            if (gVar3 != null && this.hasSetFields[3]) {
                aVar.b(3, gVar3);
            }
            g gVar4 = this.serverid;
            if (gVar4 != null && this.hasSetFields[4]) {
                aVar.b(4, gVar4);
            }
            g gVar5 = this.cookie;
            if (gVar5 != null && this.hasSetFields[5]) {
                aVar.b(5, gVar5);
            }
            if (this.hasSetFields[6]) {
                aVar.h(6, this.uin);
            }
            g gVar6 = this.ilink_deviceid;
            if (gVar6 != null && this.hasSetFields[7]) {
                aVar.b(7, gVar6);
            }
            if (this.hasSetFields[8]) {
                aVar.e(8, this.ilink_productid);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar7 = this.client_random_key;
            if (gVar7 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar7);
            }
            g gVar8 = this.server_random_key;
            if (gVar8 != null && this.hasSetFields[2]) {
                iB += gl5.a.b(2, gVar8);
            }
            g gVar9 = this.autoauth_enc_key;
            if (gVar9 != null && this.hasSetFields[3]) {
                iB += gl5.a.b(3, gVar9);
            }
            g gVar10 = this.serverid;
            if (gVar10 != null && this.hasSetFields[4]) {
                iB += gl5.a.b(4, gVar10);
            }
            g gVar11 = this.cookie;
            if (gVar11 != null && this.hasSetFields[5]) {
                iB += gl5.a.b(5, gVar11);
            }
            if (this.hasSetFields[6]) {
                iB += gl5.a.h(6, this.uin);
            }
            g gVar12 = this.ilink_deviceid;
            if (gVar12 != null && this.hasSetFields[7]) {
                iB += gl5.a.b(7, gVar12);
            }
            return this.hasSetFields[8] ? iB + gl5.a.e(8, this.ilink_productid) : iB;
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
                this.client_random_key = aVar3.d(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.server_random_key = aVar3.d(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.autoauth_enc_key = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.serverid = aVar3.d(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.cookie = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.uin = aVar3.i(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.ilink_deviceid = aVar3.d(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.ilink_productid = aVar3.g(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkDeviceSessionInfo setAutoauthEncKey(g gVar) {
        this.autoauth_enc_key = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setClientRandomKey(g gVar) {
        this.client_random_key = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setCookie(g gVar) {
        this.cookie = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setIlinkDeviceid(g gVar) {
        this.ilink_deviceid = gVar;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setIlinkProductid(int i16) {
        this.ilink_productid = i16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setServerRandomKey(g gVar) {
        this.server_random_key = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setServerid(g gVar) {
        this.serverid = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkDeviceSessionInfo setUin(long j16) {
        this.uin = j16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkDeviceSessionInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkDeviceSessionInfo parseFrom(byte[] bArr) {
        return (IlinkDeviceSessionInfo) super.parseFrom(bArr);
    }
}
