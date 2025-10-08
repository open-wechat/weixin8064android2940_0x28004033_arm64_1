package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CWebPageNeedProfile extends f {
    private static final IlinkC2CWebPageNeedProfile DEFAULT_INSTANCE = new IlinkC2CWebPageNeedProfile();
    private long connect_end;
    private long connect_start;
    private long domain_lookup_end;
    private long domain_lookup_start;
    private int downstream_throughput_kbps_estimate;
    private long fetch_start;
    private final boolean[] hasSetFields = new boolean[27];
    private int http_rtt_estimate;
    private int network_estimate_type;
    private g peer_ip;
    private int peer_port;
    private g protocol;
    private long received_bytes_count;
    private long redirect_end;
    private long redirect_start;
    private long request_end;
    private long request_start;
    private long response_end;
    private long response_start;
    private int rtt;
    private long secure_connection_end;
    private long secure_connection_start;
    private long sent_bytes_count;
    private boolean socket_reused;
    private int status_code;
    private int throughput_kbps;
    private int transport_rtt_estimate;

    public static IlinkC2CWebPageNeedProfile create() {
        return new IlinkC2CWebPageNeedProfile();
    }

    public static IlinkC2CWebPageNeedProfile getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CWebPageNeedProfile newBuilder() {
        return new IlinkC2CWebPageNeedProfile();
    }

    public IlinkC2CWebPageNeedProfile build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CWebPageNeedProfile)) {
            return false;
        }
        IlinkC2CWebPageNeedProfile ilinkC2CWebPageNeedProfile = (IlinkC2CWebPageNeedProfile) fVar;
        return oy0.f.a(Long.valueOf(this.redirect_start), Long.valueOf(ilinkC2CWebPageNeedProfile.redirect_start)) && oy0.f.a(Long.valueOf(this.redirect_end), Long.valueOf(ilinkC2CWebPageNeedProfile.redirect_end)) && oy0.f.a(Long.valueOf(this.fetch_start), Long.valueOf(ilinkC2CWebPageNeedProfile.fetch_start)) && oy0.f.a(Long.valueOf(this.domain_lookup_start), Long.valueOf(ilinkC2CWebPageNeedProfile.domain_lookup_start)) && oy0.f.a(Long.valueOf(this.domain_lookup_end), Long.valueOf(ilinkC2CWebPageNeedProfile.domain_lookup_end)) && oy0.f.a(Long.valueOf(this.connect_start), Long.valueOf(ilinkC2CWebPageNeedProfile.connect_start)) && oy0.f.a(Long.valueOf(this.connect_end), Long.valueOf(ilinkC2CWebPageNeedProfile.connect_end)) && oy0.f.a(Long.valueOf(this.secure_connection_start), Long.valueOf(ilinkC2CWebPageNeedProfile.secure_connection_start)) && oy0.f.a(Long.valueOf(this.secure_connection_end), Long.valueOf(ilinkC2CWebPageNeedProfile.secure_connection_end)) && oy0.f.a(Long.valueOf(this.request_start), Long.valueOf(ilinkC2CWebPageNeedProfile.request_start)) && oy0.f.a(Long.valueOf(this.request_end), Long.valueOf(ilinkC2CWebPageNeedProfile.request_end)) && oy0.f.a(Long.valueOf(this.response_start), Long.valueOf(ilinkC2CWebPageNeedProfile.response_start)) && oy0.f.a(Long.valueOf(this.response_end), Long.valueOf(ilinkC2CWebPageNeedProfile.response_end)) && oy0.f.a(this.protocol, ilinkC2CWebPageNeedProfile.protocol) && oy0.f.a(Integer.valueOf(this.rtt), Integer.valueOf(ilinkC2CWebPageNeedProfile.rtt)) && oy0.f.a(Integer.valueOf(this.status_code), Integer.valueOf(ilinkC2CWebPageNeedProfile.status_code)) && oy0.f.a(Integer.valueOf(this.network_estimate_type), Integer.valueOf(ilinkC2CWebPageNeedProfile.network_estimate_type)) && oy0.f.a(Integer.valueOf(this.http_rtt_estimate), Integer.valueOf(ilinkC2CWebPageNeedProfile.http_rtt_estimate)) && oy0.f.a(Integer.valueOf(this.transport_rtt_estimate), Integer.valueOf(ilinkC2CWebPageNeedProfile.transport_rtt_estimate)) && oy0.f.a(Integer.valueOf(this.downstream_throughput_kbps_estimate), Integer.valueOf(ilinkC2CWebPageNeedProfile.downstream_throughput_kbps_estimate)) && oy0.f.a(Integer.valueOf(this.throughput_kbps), Integer.valueOf(ilinkC2CWebPageNeedProfile.throughput_kbps)) && oy0.f.a(this.peer_ip, ilinkC2CWebPageNeedProfile.peer_ip) && oy0.f.a(Integer.valueOf(this.peer_port), Integer.valueOf(ilinkC2CWebPageNeedProfile.peer_port)) && oy0.f.a(Boolean.valueOf(this.socket_reused), Boolean.valueOf(ilinkC2CWebPageNeedProfile.socket_reused)) && oy0.f.a(Long.valueOf(this.sent_bytes_count), Long.valueOf(ilinkC2CWebPageNeedProfile.sent_bytes_count)) && oy0.f.a(Long.valueOf(this.received_bytes_count), Long.valueOf(ilinkC2CWebPageNeedProfile.received_bytes_count));
    }

    public long getConnectEnd() {
        return this.connect_end;
    }

    public long getConnectStart() {
        return this.connect_start;
    }

    public long getDomainLookupEnd() {
        return this.domain_lookup_end;
    }

    public long getDomainLookupStart() {
        return this.domain_lookup_start;
    }

    public int getDownstreamThroughputKbpsEstimate() {
        return this.downstream_throughput_kbps_estimate;
    }

    public long getFetchStart() {
        return this.fetch_start;
    }

    public int getHttpRttEstimate() {
        return this.http_rtt_estimate;
    }

    public int getNetworkEstimateType() {
        return this.network_estimate_type;
    }

    public g getPeerIp() {
        return this.hasSetFields[22] ? this.peer_ip : g.f181695b;
    }

    public int getPeerPort() {
        return this.peer_port;
    }

    public g getProtocol() {
        return this.hasSetFields[14] ? this.protocol : g.f181695b;
    }

    public long getReceivedBytesCount() {
        return this.received_bytes_count;
    }

    public long getRedirectEnd() {
        return this.redirect_end;
    }

    public long getRedirectStart() {
        return this.redirect_start;
    }

    public long getRequestEnd() {
        return this.request_end;
    }

    public long getRequestStart() {
        return this.request_start;
    }

    public long getResponseEnd() {
        return this.response_end;
    }

    public long getResponseStart() {
        return this.response_start;
    }

    public int getRtt() {
        return this.rtt;
    }

    public long getSecureConnectionEnd() {
        return this.secure_connection_end;
    }

    public long getSecureConnectionStart() {
        return this.secure_connection_start;
    }

    public long getSentBytesCount() {
        return this.sent_bytes_count;
    }

    public boolean getSocketReused() {
        return this.socket_reused;
    }

    public int getStatusCode() {
        return this.status_code;
    }

    public int getThroughputKbps() {
        return this.throughput_kbps;
    }

    public int getTransportRttEstimate() {
        return this.transport_rtt_estimate;
    }

    public boolean hasConnectEnd() {
        return hasFieldNumber(7);
    }

    public boolean hasConnectStart() {
        return hasFieldNumber(6);
    }

    public boolean hasDomainLookupEnd() {
        return hasFieldNumber(5);
    }

    public boolean hasDomainLookupStart() {
        return hasFieldNumber(4);
    }

    public boolean hasDownstreamThroughputKbpsEstimate() {
        return hasFieldNumber(20);
    }

    public boolean hasFetchStart() {
        return hasFieldNumber(3);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasHttpRttEstimate() {
        return hasFieldNumber(18);
    }

    public boolean hasNetworkEstimateType() {
        return hasFieldNumber(17);
    }

    public boolean hasPeerIp() {
        return hasFieldNumber(22);
    }

    public boolean hasPeerPort() {
        return hasFieldNumber(23);
    }

    public boolean hasProtocol() {
        return hasFieldNumber(14);
    }

    public boolean hasReceivedBytesCount() {
        return hasFieldNumber(26);
    }

    public boolean hasRedirectEnd() {
        return hasFieldNumber(2);
    }

    public boolean hasRedirectStart() {
        return hasFieldNumber(1);
    }

    public boolean hasRequestEnd() {
        return hasFieldNumber(11);
    }

    public boolean hasRequestStart() {
        return hasFieldNumber(10);
    }

    public boolean hasResponseEnd() {
        return hasFieldNumber(13);
    }

    public boolean hasResponseStart() {
        return hasFieldNumber(12);
    }

    public boolean hasRtt() {
        return hasFieldNumber(15);
    }

    public boolean hasSecureConnectionEnd() {
        return hasFieldNumber(9);
    }

    public boolean hasSecureConnectionStart() {
        return hasFieldNumber(8);
    }

    public boolean hasSentBytesCount() {
        return hasFieldNumber(25);
    }

    public boolean hasSocketReused() {
        return hasFieldNumber(24);
    }

    public boolean hasStatusCode() {
        return hasFieldNumber(16);
    }

    public boolean hasThroughputKbps() {
        return hasFieldNumber(21);
    }

    public boolean hasTransportRttEstimate() {
        return hasFieldNumber(19);
    }

    public IlinkC2CWebPageNeedProfile mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CWebPageNeedProfile();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.h(1, this.redirect_start);
            }
            if (this.hasSetFields[2]) {
                aVar.h(2, this.redirect_end);
            }
            if (this.hasSetFields[3]) {
                aVar.h(3, this.fetch_start);
            }
            if (this.hasSetFields[4]) {
                aVar.h(4, this.domain_lookup_start);
            }
            if (this.hasSetFields[5]) {
                aVar.h(5, this.domain_lookup_end);
            }
            if (this.hasSetFields[6]) {
                aVar.h(6, this.connect_start);
            }
            if (this.hasSetFields[7]) {
                aVar.h(7, this.connect_end);
            }
            if (this.hasSetFields[8]) {
                aVar.h(8, this.secure_connection_start);
            }
            if (this.hasSetFields[9]) {
                aVar.h(9, this.secure_connection_end);
            }
            if (this.hasSetFields[10]) {
                aVar.h(10, this.request_start);
            }
            if (this.hasSetFields[11]) {
                aVar.h(11, this.request_end);
            }
            if (this.hasSetFields[12]) {
                aVar.h(12, this.response_start);
            }
            if (this.hasSetFields[13]) {
                aVar.h(13, this.response_end);
            }
            g gVar = this.protocol;
            if (gVar != null && this.hasSetFields[14]) {
                aVar.b(14, gVar);
            }
            if (this.hasSetFields[15]) {
                aVar.e(15, this.rtt);
            }
            if (this.hasSetFields[16]) {
                aVar.e(16, this.status_code);
            }
            if (this.hasSetFields[17]) {
                aVar.e(17, this.network_estimate_type);
            }
            if (this.hasSetFields[18]) {
                aVar.e(18, this.http_rtt_estimate);
            }
            if (this.hasSetFields[19]) {
                aVar.e(19, this.transport_rtt_estimate);
            }
            if (this.hasSetFields[20]) {
                aVar.e(20, this.downstream_throughput_kbps_estimate);
            }
            if (this.hasSetFields[21]) {
                aVar.e(21, this.throughput_kbps);
            }
            g gVar2 = this.peer_ip;
            if (gVar2 != null && this.hasSetFields[22]) {
                aVar.b(22, gVar2);
            }
            if (this.hasSetFields[23]) {
                aVar.e(23, this.peer_port);
            }
            if (this.hasSetFields[24]) {
                aVar.a(24, this.socket_reused);
            }
            if (this.hasSetFields[25]) {
                aVar.h(25, this.sent_bytes_count);
            }
            if (this.hasSetFields[26]) {
                aVar.h(26, this.received_bytes_count);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = this.hasSetFields[1] ? gl5.a.h(1, this.redirect_start) + 0 : 0;
            if (this.hasSetFields[2]) {
                iH += gl5.a.h(2, this.redirect_end);
            }
            if (this.hasSetFields[3]) {
                iH += gl5.a.h(3, this.fetch_start);
            }
            if (this.hasSetFields[4]) {
                iH += gl5.a.h(4, this.domain_lookup_start);
            }
            if (this.hasSetFields[5]) {
                iH += gl5.a.h(5, this.domain_lookup_end);
            }
            if (this.hasSetFields[6]) {
                iH += gl5.a.h(6, this.connect_start);
            }
            if (this.hasSetFields[7]) {
                iH += gl5.a.h(7, this.connect_end);
            }
            if (this.hasSetFields[8]) {
                iH += gl5.a.h(8, this.secure_connection_start);
            }
            if (this.hasSetFields[9]) {
                iH += gl5.a.h(9, this.secure_connection_end);
            }
            if (this.hasSetFields[10]) {
                iH += gl5.a.h(10, this.request_start);
            }
            if (this.hasSetFields[11]) {
                iH += gl5.a.h(11, this.request_end);
            }
            if (this.hasSetFields[12]) {
                iH += gl5.a.h(12, this.response_start);
            }
            if (this.hasSetFields[13]) {
                iH += gl5.a.h(13, this.response_end);
            }
            g gVar3 = this.protocol;
            if (gVar3 != null && this.hasSetFields[14]) {
                iH += gl5.a.b(14, gVar3);
            }
            if (this.hasSetFields[15]) {
                iH += gl5.a.e(15, this.rtt);
            }
            if (this.hasSetFields[16]) {
                iH += gl5.a.e(16, this.status_code);
            }
            if (this.hasSetFields[17]) {
                iH += gl5.a.e(17, this.network_estimate_type);
            }
            if (this.hasSetFields[18]) {
                iH += gl5.a.e(18, this.http_rtt_estimate);
            }
            if (this.hasSetFields[19]) {
                iH += gl5.a.e(19, this.transport_rtt_estimate);
            }
            if (this.hasSetFields[20]) {
                iH += gl5.a.e(20, this.downstream_throughput_kbps_estimate);
            }
            if (this.hasSetFields[21]) {
                iH += gl5.a.e(21, this.throughput_kbps);
            }
            g gVar4 = this.peer_ip;
            if (gVar4 != null && this.hasSetFields[22]) {
                iH += gl5.a.b(22, gVar4);
            }
            if (this.hasSetFields[23]) {
                iH += gl5.a.e(23, this.peer_port);
            }
            if (this.hasSetFields[24]) {
                iH += gl5.a.a(24, this.socket_reused);
            }
            if (this.hasSetFields[25]) {
                iH += gl5.a.h(25, this.sent_bytes_count);
            }
            return this.hasSetFields[26] ? iH + gl5.a.h(26, this.received_bytes_count) : iH;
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
                this.redirect_start = aVar3.i(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.redirect_end = aVar3.i(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.fetch_start = aVar3.i(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.domain_lookup_start = aVar3.i(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.domain_lookup_end = aVar3.i(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.connect_start = aVar3.i(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.connect_end = aVar3.i(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.secure_connection_start = aVar3.i(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.secure_connection_end = aVar3.i(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.request_start = aVar3.i(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            case 11:
                this.request_end = aVar3.i(iIntValue);
                this.hasSetFields[11] = true;
                return 0;
            case 12:
                this.response_start = aVar3.i(iIntValue);
                this.hasSetFields[12] = true;
                return 0;
            case 13:
                this.response_end = aVar3.i(iIntValue);
                this.hasSetFields[13] = true;
                return 0;
            case 14:
                this.protocol = aVar3.d(iIntValue);
                this.hasSetFields[14] = true;
                return 0;
            case 15:
                this.rtt = aVar3.g(iIntValue);
                this.hasSetFields[15] = true;
                return 0;
            case 16:
                this.status_code = aVar3.g(iIntValue);
                this.hasSetFields[16] = true;
                return 0;
            case 17:
                this.network_estimate_type = aVar3.g(iIntValue);
                this.hasSetFields[17] = true;
                return 0;
            case 18:
                this.http_rtt_estimate = aVar3.g(iIntValue);
                this.hasSetFields[18] = true;
                return 0;
            case 19:
                this.transport_rtt_estimate = aVar3.g(iIntValue);
                this.hasSetFields[19] = true;
                return 0;
            case 20:
                this.downstream_throughput_kbps_estimate = aVar3.g(iIntValue);
                this.hasSetFields[20] = true;
                return 0;
            case 21:
                this.throughput_kbps = aVar3.g(iIntValue);
                this.hasSetFields[21] = true;
                return 0;
            case 22:
                this.peer_ip = aVar3.d(iIntValue);
                this.hasSetFields[22] = true;
                return 0;
            case 23:
                this.peer_port = aVar3.g(iIntValue);
                this.hasSetFields[23] = true;
                return 0;
            case 24:
                this.socket_reused = aVar3.c(iIntValue);
                this.hasSetFields[24] = true;
                return 0;
            case 25:
                this.sent_bytes_count = aVar3.i(iIntValue);
                this.hasSetFields[25] = true;
                return 0;
            case 26:
                this.received_bytes_count = aVar3.i(iIntValue);
                this.hasSetFields[26] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkC2CWebPageNeedProfile setConnectEnd(long j16) {
        this.connect_end = j16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setConnectStart(long j16) {
        this.connect_start = j16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setDomainLookupEnd(long j16) {
        this.domain_lookup_end = j16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setDomainLookupStart(long j16) {
        this.domain_lookup_start = j16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setDownstreamThroughputKbpsEstimate(int i16) {
        this.downstream_throughput_kbps_estimate = i16;
        this.hasSetFields[20] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setFetchStart(long j16) {
        this.fetch_start = j16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setHttpRttEstimate(int i16) {
        this.http_rtt_estimate = i16;
        this.hasSetFields[18] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setNetworkEstimateType(int i16) {
        this.network_estimate_type = i16;
        this.hasSetFields[17] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setPeerIp(g gVar) {
        this.peer_ip = gVar;
        this.hasSetFields[22] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setPeerPort(int i16) {
        this.peer_port = i16;
        this.hasSetFields[23] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setProtocol(g gVar) {
        this.protocol = gVar;
        this.hasSetFields[14] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setReceivedBytesCount(long j16) {
        this.received_bytes_count = j16;
        this.hasSetFields[26] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setRedirectEnd(long j16) {
        this.redirect_end = j16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setRedirectStart(long j16) {
        this.redirect_start = j16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setRequestEnd(long j16) {
        this.request_end = j16;
        this.hasSetFields[11] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setRequestStart(long j16) {
        this.request_start = j16;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setResponseEnd(long j16) {
        this.response_end = j16;
        this.hasSetFields[13] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setResponseStart(long j16) {
        this.response_start = j16;
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setRtt(int i16) {
        this.rtt = i16;
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setSecureConnectionEnd(long j16) {
        this.secure_connection_end = j16;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setSecureConnectionStart(long j16) {
        this.secure_connection_start = j16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setSentBytesCount(long j16) {
        this.sent_bytes_count = j16;
        this.hasSetFields[25] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setSocketReused(boolean z16) {
        this.socket_reused = z16;
        this.hasSetFields[24] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setStatusCode(int i16) {
        this.status_code = i16;
        this.hasSetFields[16] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setThroughputKbps(int i16) {
        this.throughput_kbps = i16;
        this.hasSetFields[21] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile setTransportRttEstimate(int i16) {
        this.transport_rtt_estimate = i16;
        this.hasSetFields[19] = true;
        return this;
    }

    public IlinkC2CWebPageNeedProfile mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CWebPageNeedProfile parseFrom(byte[] bArr) {
        return (IlinkC2CWebPageNeedProfile) super.parseFrom(bArr);
    }
}
