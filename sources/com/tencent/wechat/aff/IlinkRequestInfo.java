package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkRequestInfo extends f {
    private static final IlinkRequestInfo DEFAULT_INSTANCE = new IlinkRequestInfo();
    private g body;
    private IlinkReqCGIType cgi_type;
    private int cmdid;
    private IlinkContentType content_type;
    private IlinkCryptoAlgo crypto_algo;
    private final boolean[] hasSetFields = new boolean[15];
    private boolean limit_flow;
    private boolean limit_frequency;
    private boolean long_polling;
    private int long_polling_timeout;
    private IlinkNetType net_type;
    private boolean network_status_sensitive;
    private int retry_count;
    private int timeout_ms;
    private String url;

    public static IlinkRequestInfo create() {
        return new IlinkRequestInfo();
    }

    public static IlinkRequestInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkRequestInfo newBuilder() {
        return new IlinkRequestInfo();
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
        return oy0.f.a(Integer.valueOf(this.cmdid), Integer.valueOf(ilinkRequestInfo.cmdid)) && oy0.f.a(this.url, ilinkRequestInfo.url) && oy0.f.a(this.body, ilinkRequestInfo.body) && oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(ilinkRequestInfo.timeout_ms)) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(ilinkRequestInfo.retry_count)) && oy0.f.a(this.net_type, ilinkRequestInfo.net_type) && oy0.f.a(this.crypto_algo, ilinkRequestInfo.crypto_algo) && oy0.f.a(Boolean.valueOf(this.limit_flow), Boolean.valueOf(ilinkRequestInfo.limit_flow)) && oy0.f.a(Boolean.valueOf(this.limit_frequency), Boolean.valueOf(ilinkRequestInfo.limit_frequency)) && oy0.f.a(Boolean.valueOf(this.long_polling), Boolean.valueOf(ilinkRequestInfo.long_polling)) && oy0.f.a(Integer.valueOf(this.long_polling_timeout), Integer.valueOf(ilinkRequestInfo.long_polling_timeout)) && oy0.f.a(this.content_type, ilinkRequestInfo.content_type) && oy0.f.a(Boolean.valueOf(this.network_status_sensitive), Boolean.valueOf(ilinkRequestInfo.network_status_sensitive)) && oy0.f.a(this.cgi_type, ilinkRequestInfo.cgi_type);
    }

    public g getBody() {
        return this.hasSetFields[3] ? this.body : g.f181695b;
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

    public boolean hasBody() {
        return hasFieldNumber(3);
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
            IlinkNetType ilinkNetType = this.net_type;
            if (ilinkNetType != null && this.hasSetFields[6]) {
                aVar.e(6, ilinkNetType.value);
            }
            IlinkCryptoAlgo ilinkCryptoAlgo = this.crypto_algo;
            if (ilinkCryptoAlgo != null && this.hasSetFields[7]) {
                aVar.e(7, ilinkCryptoAlgo.value);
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
            IlinkContentType ilinkContentType = this.content_type;
            if (ilinkContentType != null && this.hasSetFields[12]) {
                aVar.e(12, ilinkContentType.value);
            }
            if (this.hasSetFields[13]) {
                aVar.a(13, this.network_status_sensitive);
            }
            IlinkReqCGIType ilinkReqCGIType = this.cgi_type;
            if (ilinkReqCGIType == null || !this.hasSetFields[14]) {
                return 0;
            }
            aVar.e(14, ilinkReqCGIType.value);
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.cmdid) : 0;
            String str2 = this.url;
            if (str2 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str2);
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
            IlinkNetType ilinkNetType2 = this.net_type;
            if (ilinkNetType2 != null && this.hasSetFields[6]) {
                iE += gl5.a.e(6, ilinkNetType2.value);
            }
            IlinkCryptoAlgo ilinkCryptoAlgo2 = this.crypto_algo;
            if (ilinkCryptoAlgo2 != null && this.hasSetFields[7]) {
                iE += gl5.a.e(7, ilinkCryptoAlgo2.value);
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
            IlinkContentType ilinkContentType2 = this.content_type;
            if (ilinkContentType2 != null && this.hasSetFields[12]) {
                iE += gl5.a.e(12, ilinkContentType2.value);
            }
            if (this.hasSetFields[13]) {
                iE += gl5.a.a(13, this.network_status_sensitive);
            }
            IlinkReqCGIType ilinkReqCGIType2 = this.cgi_type;
            return (ilinkReqCGIType2 == null || !this.hasSetFields[14]) ? iE : iE + gl5.a.e(14, ilinkReqCGIType2.value);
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
            default:
                return -1;
        }
    }

    public IlinkRequestInfo setBody(g gVar) {
        this.body = gVar;
        this.hasSetFields[3] = true;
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
