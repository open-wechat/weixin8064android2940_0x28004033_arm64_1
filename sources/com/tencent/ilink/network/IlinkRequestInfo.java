package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkRequestInfo extends f {
    private static final IlinkRequestInfo DEFAULT_INSTANCE = new IlinkRequestInfo();
    private String auth_h5_url;
    private g body;
    private int cgi_method;
    private IlinkReqCGIType cgi_type;
    private int cmdid;
    private IlinkContentType content_type;
    private IlinkCryptoAlgo crypto_algo;
    private boolean limit_flow;
    private boolean limit_frequency;
    private boolean long_polling;
    private int long_polling_timeout;
    private IlinkNetType net_type;
    private boolean network_status_sensitive;
    private int retry_count;
    private int timeout_ms;
    private String url;
    private LinkedList<HttpHeader> cgi_header = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[18];

    public static IlinkRequestInfo create() {
        return new IlinkRequestInfo();
    }

    public static IlinkRequestInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkRequestInfo newBuilder() {
        return new IlinkRequestInfo();
    }

    public IlinkRequestInfo addAllElementCgiHeader(Collection<HttpHeader> collection) {
        this.cgi_header.addAll(collection);
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkRequestInfo addElementCgiHeader(HttpHeader httpHeader) {
        this.cgi_header.add(httpHeader);
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkRequestInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkRequestInfo)) {
            return false;
        }
        IlinkRequestInfo ilinkRequestInfo = (IlinkRequestInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.cmdid), Integer.valueOf(ilinkRequestInfo.cmdid)) && oy0.f.a(this.url, ilinkRequestInfo.url) && oy0.f.a(this.body, ilinkRequestInfo.body) && oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(ilinkRequestInfo.timeout_ms)) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(ilinkRequestInfo.retry_count)) && oy0.f.a(this.net_type, ilinkRequestInfo.net_type) && oy0.f.a(this.crypto_algo, ilinkRequestInfo.crypto_algo) && oy0.f.a(Boolean.valueOf(this.limit_flow), Boolean.valueOf(ilinkRequestInfo.limit_flow)) && oy0.f.a(Boolean.valueOf(this.limit_frequency), Boolean.valueOf(ilinkRequestInfo.limit_frequency)) && oy0.f.a(Boolean.valueOf(this.long_polling), Boolean.valueOf(ilinkRequestInfo.long_polling)) && oy0.f.a(Integer.valueOf(this.long_polling_timeout), Integer.valueOf(ilinkRequestInfo.long_polling_timeout)) && oy0.f.a(this.content_type, ilinkRequestInfo.content_type) && oy0.f.a(Boolean.valueOf(this.network_status_sensitive), Boolean.valueOf(ilinkRequestInfo.network_status_sensitive)) && oy0.f.a(this.cgi_type, ilinkRequestInfo.cgi_type) && oy0.f.a(this.cgi_header, ilinkRequestInfo.cgi_header) && oy0.f.a(Integer.valueOf(this.cgi_method), Integer.valueOf(ilinkRequestInfo.cgi_method)) && oy0.f.a(this.auth_h5_url, ilinkRequestInfo.auth_h5_url);
    }

    public String getAuthH5Url() {
        return this.hasSetFields[17] ? this.auth_h5_url : "";
    }

    public g getBody() {
        return this.hasSetFields[3] ? this.body : g.f181695b;
    }

    public LinkedList<HttpHeader> getCgiHeader() {
        return this.cgi_header;
    }

    public int getCgiMethod() {
        return this.cgi_method;
    }

    public IlinkReqCGIType getCgiType() {
        return this.hasSetFields[14] ? this.cgi_type : IlinkReqCGIType.kIlinkCGITypeDirect;
    }

    public int getCmdid() {
        return this.cmdid;
    }

    public IlinkContentType getContentType() {
        return this.hasSetFields[12] ? this.content_type : IlinkContentType.kIlinkContentTypeDefault;
    }

    public IlinkCryptoAlgo getCryptoAlgo() {
        return this.hasSetFields[7] ? this.crypto_algo : IlinkCryptoAlgo.kIlinkNoCrypto;
    }

    public boolean getLimitFlow() {
        return this.limit_flow;
    }

    public boolean getLimitFrequency() {
        return this.limit_frequency;
    }

    public boolean getLongPolling() {
        return this.long_polling;
    }

    public int getLongPollingTimeout() {
        return this.long_polling_timeout;
    }

    public IlinkNetType getNetType() {
        return this.hasSetFields[6] ? this.net_type : IlinkNetType.kIlinkShortlink;
    }

    public boolean getNetworkStatusSensitive() {
        return this.network_status_sensitive;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public String getUrl() {
        return this.hasSetFields[2] ? this.url : "";
    }

    public boolean hasAuthH5Url() {
        return hasFieldNumber(17);
    }

    public boolean hasBody() {
        return hasFieldNumber(3);
    }

    public boolean hasCgiHeader() {
        return hasFieldNumber(15);
    }

    public boolean hasCgiMethod() {
        return hasFieldNumber(16);
    }

    public boolean hasCgiType() {
        return hasFieldNumber(14);
    }

    public boolean hasCmdid() {
        return hasFieldNumber(1);
    }

    public boolean hasContentType() {
        return hasFieldNumber(12);
    }

    public boolean hasCryptoAlgo() {
        return hasFieldNumber(7);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLimitFlow() {
        return hasFieldNumber(8);
    }

    public boolean hasLimitFrequency() {
        return hasFieldNumber(9);
    }

    public boolean hasLongPolling() {
        return hasFieldNumber(10);
    }

    public boolean hasLongPollingTimeout() {
        return hasFieldNumber(11);
    }

    public boolean hasNetType() {
        return hasFieldNumber(6);
    }

    public boolean hasNetworkStatusSensitive() {
        return hasFieldNumber(13);
    }

    public boolean hasRetryCount() {
        return hasFieldNumber(5);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(4);
    }

    public boolean hasUrl() {
        return hasFieldNumber(2);
    }

    public IlinkRequestInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkRequestInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.cmdid);
            }
            String str = this.url;
            if (str != null && this.hasSetFields[2]) {
                aVar.j(2, str);
            }
            g gVar = this.body;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.timeout_ms);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.retry_count);
            }
            if (this.hasSetFields[6]) {
                aVar.e(6, this.net_type.value);
            }
            if (this.hasSetFields[7]) {
                aVar.e(7, this.crypto_algo.value);
            }
            if (this.hasSetFields[8]) {
                aVar.a(8, this.limit_flow);
            }
            if (this.hasSetFields[9]) {
                aVar.a(9, this.limit_frequency);
            }
            if (this.hasSetFields[10]) {
                aVar.a(10, this.long_polling);
            }
            if (this.hasSetFields[11]) {
                aVar.e(11, this.long_polling_timeout);
            }
            if (this.hasSetFields[12]) {
                aVar.e(12, this.content_type.value);
            }
            if (this.hasSetFields[13]) {
                aVar.a(13, this.network_status_sensitive);
            }
            if (this.hasSetFields[14]) {
                aVar.e(14, this.cgi_type.value);
            }
            aVar.g(15, 8, this.cgi_header);
            if (this.hasSetFields[16]) {
                aVar.e(16, this.cgi_method);
            }
            String str2 = this.auth_h5_url;
            if (str2 != null && this.hasSetFields[17]) {
                aVar.j(17, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? gl5.a.e(1, this.cmdid) + 0 : 0;
            String str3 = this.url;
            if (str3 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str3);
            }
            g gVar2 = this.body;
            if (gVar2 != null && this.hasSetFields[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.timeout_ms);
            }
            if (this.hasSetFields[5]) {
                iE += gl5.a.e(5, this.retry_count);
            }
            if (this.hasSetFields[6]) {
                iE += gl5.a.e(6, this.net_type.value);
            }
            if (this.hasSetFields[7]) {
                iE += gl5.a.e(7, this.crypto_algo.value);
            }
            if (this.hasSetFields[8]) {
                iE += gl5.a.a(8, this.limit_flow);
            }
            if (this.hasSetFields[9]) {
                iE += gl5.a.a(9, this.limit_frequency);
            }
            if (this.hasSetFields[10]) {
                iE += gl5.a.a(10, this.long_polling);
            }
            if (this.hasSetFields[11]) {
                iE += gl5.a.e(11, this.long_polling_timeout);
            }
            if (this.hasSetFields[12]) {
                iE += gl5.a.e(12, this.content_type.value);
            }
            if (this.hasSetFields[13]) {
                iE += gl5.a.a(13, this.network_status_sensitive);
            }
            if (this.hasSetFields[14]) {
                iE += gl5.a.e(14, this.cgi_type.value);
            }
            int iG = iE + gl5.a.g(15, 8, this.cgi_header);
            if (this.hasSetFields[16]) {
                iG += gl5.a.e(16, this.cgi_method);
            }
            String str4 = this.auth_h5_url;
            return (str4 == null || !this.hasSetFields[17]) ? iG : iG + gl5.a.j(17, str4);
        }
        if (i16 == 2) {
            this.cgi_header.clear();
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
                this.cmdid = aVar3.g(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.url = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.body = aVar3.d(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.timeout_ms = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.retry_count = aVar3.g(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.net_type = IlinkNetType.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.crypto_algo = IlinkCryptoAlgo.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.limit_flow = aVar3.c(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.limit_frequency = aVar3.c(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.long_polling = aVar3.c(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            case 11:
                this.long_polling_timeout = aVar3.g(iIntValue);
                this.hasSetFields[11] = true;
                return 0;
            case 12:
                this.content_type = IlinkContentType.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[12] = true;
                return 0;
            case 13:
                this.network_status_sensitive = aVar3.c(iIntValue);
                this.hasSetFields[13] = true;
                return 0;
            case 14:
                this.cgi_type = IlinkReqCGIType.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    HttpHeader httpHeader = new HttpHeader();
                    if (bArr != null && bArr.length > 0) {
                        httpHeader.parseFrom(bArr);
                    }
                    this.cgi_header.add(httpHeader);
                }
                this.hasSetFields[15] = true;
                return 0;
            case 16:
                this.cgi_method = aVar3.g(iIntValue);
                this.hasSetFields[16] = true;
                return 0;
            case 17:
                this.auth_h5_url = aVar3.k(iIntValue);
                this.hasSetFields[17] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkRequestInfo setAuthH5Url(String str) {
        this.auth_h5_url = str;
        this.hasSetFields[17] = true;
        return this;
    }

    public IlinkRequestInfo setBody(g gVar) {
        this.body = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkRequestInfo setCgiHeader(LinkedList<HttpHeader> linkedList) {
        this.cgi_header = linkedList;
        this.hasSetFields[15] = true;
        return this;
    }

    public IlinkRequestInfo setCgiMethod(int i16) {
        this.cgi_method = i16;
        this.hasSetFields[16] = true;
        return this;
    }

    public IlinkRequestInfo setCgiType(IlinkReqCGIType ilinkReqCGIType) {
        this.cgi_type = ilinkReqCGIType;
        this.hasSetFields[14] = true;
        return this;
    }

    public IlinkRequestInfo setCmdid(int i16) {
        this.cmdid = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkRequestInfo setContentType(IlinkContentType ilinkContentType) {
        this.content_type = ilinkContentType;
        this.hasSetFields[12] = true;
        return this;
    }

    public IlinkRequestInfo setCryptoAlgo(IlinkCryptoAlgo ilinkCryptoAlgo) {
        this.crypto_algo = ilinkCryptoAlgo;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkRequestInfo setLimitFlow(boolean z16) {
        this.limit_flow = z16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkRequestInfo setLimitFrequency(boolean z16) {
        this.limit_frequency = z16;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkRequestInfo setLongPolling(boolean z16) {
        this.long_polling = z16;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkRequestInfo setLongPollingTimeout(int i16) {
        this.long_polling_timeout = i16;
        this.hasSetFields[11] = true;
        return this;
    }

    public IlinkRequestInfo setNetType(IlinkNetType ilinkNetType) {
        this.net_type = ilinkNetType;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkRequestInfo setNetworkStatusSensitive(boolean z16) {
        this.network_status_sensitive = z16;
        this.hasSetFields[13] = true;
        return this;
    }

    public IlinkRequestInfo setRetryCount(int i16) {
        this.retry_count = i16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkRequestInfo setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkRequestInfo setUrl(String str) {
        this.url = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkRequestInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkRequestInfo parseFrom(byte[] bArr) {
        return (IlinkRequestInfo) super.parseFrom(bArr);
    }
}
