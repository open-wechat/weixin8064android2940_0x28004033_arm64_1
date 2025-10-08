package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkAppCommSessionInfo extends f {
    private static final IlinkAppCommSessionInfo DEFAULT_INSTANCE = new IlinkAppCommSessionInfo();
    private IlinkAppAuthFlag auth_flag;
    private g autoauth_enc_key;
    private g client_session_key;
    private H5TransferRouteInfo h5_transfer_route_info;
    private final boolean[] hasSetFields = new boolean[8];
    private g server_session_key;
    private g serverid;
    private long uin;

    public static IlinkAppCommSessionInfo create() {
        return new IlinkAppCommSessionInfo();
    }

    public static IlinkAppCommSessionInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAppCommSessionInfo newBuilder() {
        return new IlinkAppCommSessionInfo();
    }

    public IlinkAppCommSessionInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkAppCommSessionInfo)) {
            return false;
        }
        IlinkAppCommSessionInfo ilinkAppCommSessionInfo = (IlinkAppCommSessionInfo) fVar;
        return oy0.f.a(this.client_session_key, ilinkAppCommSessionInfo.client_session_key) && oy0.f.a(this.server_session_key, ilinkAppCommSessionInfo.server_session_key) && oy0.f.a(this.autoauth_enc_key, ilinkAppCommSessionInfo.autoauth_enc_key) && oy0.f.a(Long.valueOf(this.uin), Long.valueOf(ilinkAppCommSessionInfo.uin)) && oy0.f.a(this.serverid, ilinkAppCommSessionInfo.serverid) && oy0.f.a(this.auth_flag, ilinkAppCommSessionInfo.auth_flag) && oy0.f.a(this.h5_transfer_route_info, ilinkAppCommSessionInfo.h5_transfer_route_info);
    }

    public IlinkAppAuthFlag getAuthFlag() {
        return this.hasSetFields[6] ? this.auth_flag : IlinkAppAuthFlag.kIlinkAppNoSessionEncrypt;
    }

    public g getAutoauthEncKey() {
        return this.hasSetFields[3] ? this.autoauth_enc_key : g.f181695b;
    }

    public g getClientSessionKey() {
        return this.hasSetFields[1] ? this.client_session_key : g.f181695b;
    }

    public H5TransferRouteInfo getH5TransferRouteInfo() {
        return this.hasSetFields[7] ? this.h5_transfer_route_info : H5TransferRouteInfo.create();
    }

    public g getServerSessionKey() {
        return this.hasSetFields[2] ? this.server_session_key : g.f181695b;
    }

    public g getServerid() {
        return this.hasSetFields[5] ? this.serverid : g.f181695b;
    }

    public long getUin() {
        return this.uin;
    }

    public boolean hasAuthFlag() {
        return hasFieldNumber(6);
    }

    public boolean hasAutoauthEncKey() {
        return hasFieldNumber(3);
    }

    public boolean hasClientSessionKey() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasH5TransferRouteInfo() {
        return hasFieldNumber(7);
    }

    public boolean hasServerSessionKey() {
        return hasFieldNumber(2);
    }

    public boolean hasServerid() {
        return hasFieldNumber(5);
    }

    public boolean hasUin() {
        return hasFieldNumber(4);
    }

    public IlinkAppCommSessionInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAppCommSessionInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.client_session_key;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            g gVar2 = this.server_session_key;
            if (gVar2 != null && this.hasSetFields[2]) {
                aVar.b(2, gVar2);
            }
            g gVar3 = this.autoauth_enc_key;
            if (gVar3 != null && this.hasSetFields[3]) {
                aVar.b(3, gVar3);
            }
            if (this.hasSetFields[4]) {
                aVar.h(4, this.uin);
            }
            g gVar4 = this.serverid;
            if (gVar4 != null && this.hasSetFields[5]) {
                aVar.b(5, gVar4);
            }
            if (this.hasSetFields[6]) {
                aVar.e(6, this.auth_flag.value);
            }
            H5TransferRouteInfo h5TransferRouteInfo = this.h5_transfer_route_info;
            if (h5TransferRouteInfo != null && this.hasSetFields[7]) {
                aVar.i(7, h5TransferRouteInfo.computeSize());
                this.h5_transfer_route_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar5 = this.client_session_key;
            if (gVar5 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.b(1, gVar5);
            }
            g gVar6 = this.server_session_key;
            if (gVar6 != null && this.hasSetFields[2]) {
                iE += gl5.a.b(2, gVar6);
            }
            g gVar7 = this.autoauth_enc_key;
            if (gVar7 != null && this.hasSetFields[3]) {
                iE += gl5.a.b(3, gVar7);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.h(4, this.uin);
            }
            g gVar8 = this.serverid;
            if (gVar8 != null && this.hasSetFields[5]) {
                iE += gl5.a.b(5, gVar8);
            }
            if (this.hasSetFields[6]) {
                iE += gl5.a.e(6, this.auth_flag.value);
            }
            H5TransferRouteInfo h5TransferRouteInfo2 = this.h5_transfer_route_info;
            return (h5TransferRouteInfo2 == null || !this.hasSetFields[7]) ? iE : iE + gl5.a.i(7, h5TransferRouteInfo2.computeSize());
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
                this.client_session_key = aVar3.d(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.server_session_key = aVar3.d(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.autoauth_enc_key = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.uin = aVar3.i(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.serverid = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.auth_flag = IlinkAppAuthFlag.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    H5TransferRouteInfo h5TransferRouteInfo3 = new H5TransferRouteInfo();
                    if (bArr != null && bArr.length > 0) {
                        h5TransferRouteInfo3.parseFrom(bArr);
                    }
                    this.h5_transfer_route_info = h5TransferRouteInfo3;
                }
                this.hasSetFields[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkAppCommSessionInfo setAuthFlag(IlinkAppAuthFlag ilinkAppAuthFlag) {
        this.auth_flag = ilinkAppAuthFlag;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkAppCommSessionInfo setAutoauthEncKey(g gVar) {
        this.autoauth_enc_key = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkAppCommSessionInfo setClientSessionKey(g gVar) {
        this.client_session_key = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppCommSessionInfo setH5TransferRouteInfo(H5TransferRouteInfo h5TransferRouteInfo) {
        this.h5_transfer_route_info = h5TransferRouteInfo;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkAppCommSessionInfo setServerSessionKey(g gVar) {
        this.server_session_key = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkAppCommSessionInfo setServerid(g gVar) {
        this.serverid = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkAppCommSessionInfo setUin(long j16) {
        this.uin = j16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkAppCommSessionInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAppCommSessionInfo parseFrom(byte[] bArr) {
        return (IlinkAppCommSessionInfo) super.parseFrom(bArr);
    }
}
