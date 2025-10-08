package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkAppGetSessionInfo extends f {
    private static final IlinkAppGetSessionInfo DEFAULT_INSTANCE = new IlinkAppGetSessionInfo();
    private g client_session_key;
    private g cookie;
    private H5TransferRouteInfo h5_transfer_route_info;
    private final boolean[] hasSetFields = new boolean[8];
    private long real_uin;
    private g server_session_key;
    private g serverid;
    private long show_uin;

    public static IlinkAppGetSessionInfo create() {
        return new IlinkAppGetSessionInfo();
    }

    public static IlinkAppGetSessionInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAppGetSessionInfo newBuilder() {
        return new IlinkAppGetSessionInfo();
    }

    public IlinkAppGetSessionInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkAppGetSessionInfo)) {
            return false;
        }
        IlinkAppGetSessionInfo ilinkAppGetSessionInfo = (IlinkAppGetSessionInfo) fVar;
        return oy0.f.a(Long.valueOf(this.real_uin), Long.valueOf(ilinkAppGetSessionInfo.real_uin)) && oy0.f.a(Long.valueOf(this.show_uin), Long.valueOf(ilinkAppGetSessionInfo.show_uin)) && oy0.f.a(this.client_session_key, ilinkAppGetSessionInfo.client_session_key) && oy0.f.a(this.server_session_key, ilinkAppGetSessionInfo.server_session_key) && oy0.f.a(this.serverid, ilinkAppGetSessionInfo.serverid) && oy0.f.a(this.cookie, ilinkAppGetSessionInfo.cookie) && oy0.f.a(this.h5_transfer_route_info, ilinkAppGetSessionInfo.h5_transfer_route_info);
    }

    public g getClientSessionKey() {
        return this.hasSetFields[3] ? this.client_session_key : g.f181695b;
    }

    public g getCookie() {
        return this.hasSetFields[6] ? this.cookie : g.f181695b;
    }

    public H5TransferRouteInfo getH5TransferRouteInfo() {
        return this.hasSetFields[7] ? this.h5_transfer_route_info : H5TransferRouteInfo.create();
    }

    public long getRealUin() {
        return this.real_uin;
    }

    public g getServerSessionKey() {
        return this.hasSetFields[4] ? this.server_session_key : g.f181695b;
    }

    public g getServerid() {
        return this.hasSetFields[5] ? this.serverid : g.f181695b;
    }

    public long getShowUin() {
        return this.show_uin;
    }

    public boolean hasClientSessionKey() {
        return hasFieldNumber(3);
    }

    public boolean hasCookie() {
        return hasFieldNumber(6);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasH5TransferRouteInfo() {
        return hasFieldNumber(7);
    }

    public boolean hasRealUin() {
        return hasFieldNumber(1);
    }

    public boolean hasServerSessionKey() {
        return hasFieldNumber(4);
    }

    public boolean hasServerid() {
        return hasFieldNumber(5);
    }

    public boolean hasShowUin() {
        return hasFieldNumber(2);
    }

    public IlinkAppGetSessionInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAppGetSessionInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.h(1, this.real_uin);
            }
            if (this.hasSetFields[2]) {
                aVar.h(2, this.show_uin);
            }
            g gVar = this.client_session_key;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            g gVar2 = this.server_session_key;
            if (gVar2 != null && this.hasSetFields[4]) {
                aVar.b(4, gVar2);
            }
            g gVar3 = this.serverid;
            if (gVar3 != null && this.hasSetFields[5]) {
                aVar.b(5, gVar3);
            }
            g gVar4 = this.cookie;
            if (gVar4 != null && this.hasSetFields[6]) {
                aVar.b(6, gVar4);
            }
            H5TransferRouteInfo h5TransferRouteInfo = this.h5_transfer_route_info;
            if (h5TransferRouteInfo != null && this.hasSetFields[7]) {
                aVar.i(7, h5TransferRouteInfo.computeSize());
                this.h5_transfer_route_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = this.hasSetFields[1] ? 0 + gl5.a.h(1, this.real_uin) : 0;
            if (this.hasSetFields[2]) {
                iH += gl5.a.h(2, this.show_uin);
            }
            g gVar5 = this.client_session_key;
            if (gVar5 != null && this.hasSetFields[3]) {
                iH += gl5.a.b(3, gVar5);
            }
            g gVar6 = this.server_session_key;
            if (gVar6 != null && this.hasSetFields[4]) {
                iH += gl5.a.b(4, gVar6);
            }
            g gVar7 = this.serverid;
            if (gVar7 != null && this.hasSetFields[5]) {
                iH += gl5.a.b(5, gVar7);
            }
            g gVar8 = this.cookie;
            if (gVar8 != null && this.hasSetFields[6]) {
                iH += gl5.a.b(6, gVar8);
            }
            H5TransferRouteInfo h5TransferRouteInfo2 = this.h5_transfer_route_info;
            return (h5TransferRouteInfo2 == null || !this.hasSetFields[7]) ? iH : iH + gl5.a.i(7, h5TransferRouteInfo2.computeSize());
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
                this.real_uin = aVar3.i(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.show_uin = aVar3.i(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.client_session_key = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.server_session_key = aVar3.d(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.serverid = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.cookie = aVar3.d(iIntValue);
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

    public IlinkAppGetSessionInfo setClientSessionKey(g gVar) {
        this.client_session_key = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkAppGetSessionInfo setCookie(g gVar) {
        this.cookie = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkAppGetSessionInfo setH5TransferRouteInfo(H5TransferRouteInfo h5TransferRouteInfo) {
        this.h5_transfer_route_info = h5TransferRouteInfo;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkAppGetSessionInfo setRealUin(long j16) {
        this.real_uin = j16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppGetSessionInfo setServerSessionKey(g gVar) {
        this.server_session_key = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkAppGetSessionInfo setServerid(g gVar) {
        this.serverid = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkAppGetSessionInfo setShowUin(long j16) {
        this.show_uin = j16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkAppGetSessionInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAppGetSessionInfo parseFrom(byte[] bArr) {
        return (IlinkAppGetSessionInfo) super.parseFrom(bArr);
    }
}
