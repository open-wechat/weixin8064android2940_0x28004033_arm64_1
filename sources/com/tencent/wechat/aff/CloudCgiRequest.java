package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class CloudCgiRequest extends f {
    private static final CloudCgiRequest DEFAULT_INSTANCE = new CloudCgiRequest();
    private CloudCgiType cgi_type;
    private int cloud_taskid;
    private final boolean[] hasSetFields = new boolean[6];
    private boolean long_polling;
    private g request_body;
    private int timeout_ms;

    public static CloudCgiRequest create() {
        return new CloudCgiRequest();
    }

    public static CloudCgiRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static CloudCgiRequest newBuilder() {
        return new CloudCgiRequest();
    }

    public CloudCgiRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof CloudCgiRequest)) {
            return false;
        }
        CloudCgiRequest cloudCgiRequest = (CloudCgiRequest) fVar;
        return oy0.f.a(this.cgi_type, cloudCgiRequest.cgi_type) && oy0.f.a(Integer.valueOf(this.cloud_taskid), Integer.valueOf(cloudCgiRequest.cloud_taskid)) && oy0.f.a(this.request_body, cloudCgiRequest.request_body) && oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(cloudCgiRequest.timeout_ms)) && oy0.f.a(Boolean.valueOf(this.long_polling), Boolean.valueOf(cloudCgiRequest.long_polling));
    }

    public CloudCgiType getCgiType() {
        return this.hasSetFields[1] ? this.cgi_type : CloudCgiType.kAuthRequest;
    }

    public int getCloudTaskid() {
        return this.cloud_taskid;
    }

    public boolean getLongPolling() {
        return this.long_polling;
    }

    public g getRequestBody() {
        return this.hasSetFields[3] ? this.request_body : g.f181695b;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public boolean hasCgiType() {
        return hasFieldNumber(1);
    }

    public boolean hasCloudTaskid() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLongPolling() {
        return hasFieldNumber(5);
    }

    public boolean hasRequestBody() {
        return hasFieldNumber(3);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(4);
    }

    public CloudCgiRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new CloudCgiRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            CloudCgiType cloudCgiType = this.cgi_type;
            if (cloudCgiType != null && this.hasSetFields[1]) {
                aVar.e(1, cloudCgiType.value);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.cloud_taskid);
            }
            g gVar = this.request_body;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.timeout_ms);
            }
            if (this.hasSetFields[5]) {
                aVar.a(5, this.long_polling);
            }
            return 0;
        }
        if (i16 == 1) {
            CloudCgiType cloudCgiType2 = this.cgi_type;
            if (cloudCgiType2 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.e(1, cloudCgiType2.value);
            }
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.cloud_taskid);
            }
            g gVar2 = this.request_body;
            if (gVar2 != null && this.hasSetFields[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.timeout_ms);
            }
            return this.hasSetFields[5] ? iE + gl5.a.a(5, this.long_polling) : iE;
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
            this.cgi_type = CloudCgiType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.cloud_taskid = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.request_body = aVar3.d(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.timeout_ms = aVar3.g(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.long_polling = aVar3.c(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public CloudCgiRequest setCgiType(CloudCgiType cloudCgiType) {
        this.cgi_type = cloudCgiType;
        this.hasSetFields[1] = true;
        return this;
    }

    public CloudCgiRequest setCloudTaskid(int i16) {
        this.cloud_taskid = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public CloudCgiRequest setLongPolling(boolean z16) {
        this.long_polling = z16;
        this.hasSetFields[5] = true;
        return this;
    }

    public CloudCgiRequest setRequestBody(g gVar) {
        this.request_body = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public CloudCgiRequest setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public CloudCgiRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public CloudCgiRequest parseFrom(byte[] bArr) {
        return (CloudCgiRequest) super.parseFrom(bArr);
    }
}
