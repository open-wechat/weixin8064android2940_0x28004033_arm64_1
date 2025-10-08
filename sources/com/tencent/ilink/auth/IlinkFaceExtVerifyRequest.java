package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkFaceExtVerifyRequest extends f {
    private static final IlinkFaceExtVerifyRequest DEFAULT_INSTANCE = new IlinkFaceExtVerifyRequest();
    private g business_req;
    private BusinessType business_type;
    private final boolean[] hasSetFields = new boolean[6];
    private int retry_count;
    private int timeout_ms;
    private FaceExtVerifyType type;

    public static IlinkFaceExtVerifyRequest create() {
        return new IlinkFaceExtVerifyRequest();
    }

    public static IlinkFaceExtVerifyRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkFaceExtVerifyRequest newBuilder() {
        return new IlinkFaceExtVerifyRequest();
    }

    public IlinkFaceExtVerifyRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkFaceExtVerifyRequest)) {
            return false;
        }
        IlinkFaceExtVerifyRequest ilinkFaceExtVerifyRequest = (IlinkFaceExtVerifyRequest) fVar;
        return oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(ilinkFaceExtVerifyRequest.timeout_ms)) && oy0.f.a(this.type, ilinkFaceExtVerifyRequest.type) && oy0.f.a(this.business_type, ilinkFaceExtVerifyRequest.business_type) && oy0.f.a(this.business_req, ilinkFaceExtVerifyRequest.business_req) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(ilinkFaceExtVerifyRequest.retry_count));
    }

    public g getBusinessReq() {
        return this.hasSetFields[4] ? this.business_req : g.f181695b;
    }

    public BusinessType getBusinessType() {
        return this.hasSetFields[3] ? this.business_type : BusinessType.kBusinessTypeUnknown;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public FaceExtVerifyType getType() {
        return this.hasSetFields[2] ? this.type : FaceExtVerifyType.kFaceExtVerifyType_WxBase_Begin;
    }

    public boolean hasBusinessReq() {
        return hasFieldNumber(4);
    }

    public boolean hasBusinessType() {
        return hasFieldNumber(3);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasRetryCount() {
        return hasFieldNumber(5);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(1);
    }

    public boolean hasType() {
        return hasFieldNumber(2);
    }

    public IlinkFaceExtVerifyRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkFaceExtVerifyRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.timeout_ms);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.type.value);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.business_type.value);
            }
            g gVar = this.business_req;
            if (gVar != null && this.hasSetFields[4]) {
                aVar.b(4, gVar);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.retry_count);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.timeout_ms) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.type.value);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.e(3, this.business_type.value);
            }
            g gVar2 = this.business_req;
            if (gVar2 != null && this.hasSetFields[4]) {
                iE += gl5.a.b(4, gVar2);
            }
            return this.hasSetFields[5] ? iE + gl5.a.e(5, this.retry_count) : iE;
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
            this.timeout_ms = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.type = FaceExtVerifyType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.business_type = BusinessType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.business_req = aVar3.d(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.retry_count = aVar3.g(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkFaceExtVerifyRequest setBusinessReq(g gVar) {
        this.business_req = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkFaceExtVerifyRequest setBusinessType(BusinessType businessType) {
        this.business_type = businessType;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkFaceExtVerifyRequest setRetryCount(int i16) {
        this.retry_count = i16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkFaceExtVerifyRequest setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkFaceExtVerifyRequest setType(FaceExtVerifyType faceExtVerifyType) {
        this.type = faceExtVerifyType;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkFaceExtVerifyRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkFaceExtVerifyRequest parseFrom(byte[] bArr) {
        return (IlinkFaceExtVerifyRequest) super.parseFrom(bArr);
    }
}
