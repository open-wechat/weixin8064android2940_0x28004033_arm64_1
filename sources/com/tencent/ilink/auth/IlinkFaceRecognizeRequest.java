package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkFaceRecognizeRequest extends f {
    private static final IlinkFaceRecognizeRequest DEFAULT_INSTANCE = new IlinkFaceRecognizeRequest();
    private FaceDataType data_type;
    private g face_data;
    private final boolean[] hasSetFields = new boolean[8];
    private FaceRecognizeType recg_type;
    private int retry_count;
    private int timeout_ms;
    private g wxbase_req;
    private g wxpay_req;

    public static IlinkFaceRecognizeRequest create() {
        return new IlinkFaceRecognizeRequest();
    }

    public static IlinkFaceRecognizeRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkFaceRecognizeRequest newBuilder() {
        return new IlinkFaceRecognizeRequest();
    }

    public IlinkFaceRecognizeRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkFaceRecognizeRequest)) {
            return false;
        }
        IlinkFaceRecognizeRequest ilinkFaceRecognizeRequest = (IlinkFaceRecognizeRequest) fVar;
        return oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(ilinkFaceRecognizeRequest.timeout_ms)) && oy0.f.a(this.recg_type, ilinkFaceRecognizeRequest.recg_type) && oy0.f.a(this.data_type, ilinkFaceRecognizeRequest.data_type) && oy0.f.a(this.face_data, ilinkFaceRecognizeRequest.face_data) && oy0.f.a(this.wxbase_req, ilinkFaceRecognizeRequest.wxbase_req) && oy0.f.a(this.wxpay_req, ilinkFaceRecognizeRequest.wxpay_req) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(ilinkFaceRecognizeRequest.retry_count));
    }

    public FaceDataType getDataType() {
        return this.hasSetFields[3] ? this.data_type : FaceDataType.kFaceDataType_3D;
    }

    public g getFaceData() {
        return this.hasSetFields[4] ? this.face_data : g.f181695b;
    }

    public FaceRecognizeType getRecgType() {
        return this.hasSetFields[2] ? this.recg_type : FaceRecognizeType.kFaceRecognizeType_WxPayOnly;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public g getWxbaseReq() {
        return this.hasSetFields[5] ? this.wxbase_req : g.f181695b;
    }

    public g getWxpayReq() {
        return this.hasSetFields[6] ? this.wxpay_req : g.f181695b;
    }

    public boolean hasDataType() {
        return hasFieldNumber(3);
    }

    public boolean hasFaceData() {
        return hasFieldNumber(4);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasRecgType() {
        return hasFieldNumber(2);
    }

    public boolean hasRetryCount() {
        return hasFieldNumber(7);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(1);
    }

    public boolean hasWxbaseReq() {
        return hasFieldNumber(5);
    }

    public boolean hasWxpayReq() {
        return hasFieldNumber(6);
    }

    public IlinkFaceRecognizeRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkFaceRecognizeRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.timeout_ms);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.recg_type.value);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.data_type.value);
            }
            g gVar = this.face_data;
            if (gVar != null && this.hasSetFields[4]) {
                aVar.b(4, gVar);
            }
            g gVar2 = this.wxbase_req;
            if (gVar2 != null && this.hasSetFields[5]) {
                aVar.b(5, gVar2);
            }
            g gVar3 = this.wxpay_req;
            if (gVar3 != null && this.hasSetFields[6]) {
                aVar.b(6, gVar3);
            }
            if (this.hasSetFields[7]) {
                aVar.e(7, this.retry_count);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.timeout_ms) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.recg_type.value);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.e(3, this.data_type.value);
            }
            g gVar4 = this.face_data;
            if (gVar4 != null && this.hasSetFields[4]) {
                iE += gl5.a.b(4, gVar4);
            }
            g gVar5 = this.wxbase_req;
            if (gVar5 != null && this.hasSetFields[5]) {
                iE += gl5.a.b(5, gVar5);
            }
            g gVar6 = this.wxpay_req;
            if (gVar6 != null && this.hasSetFields[6]) {
                iE += gl5.a.b(6, gVar6);
            }
            return this.hasSetFields[7] ? iE + gl5.a.e(7, this.retry_count) : iE;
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
                this.recg_type = FaceRecognizeType.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.data_type = FaceDataType.forNumber(aVar3.g(iIntValue));
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.face_data = aVar3.d(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.wxbase_req = aVar3.d(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.wxpay_req = aVar3.d(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.retry_count = aVar3.g(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkFaceRecognizeRequest setDataType(FaceDataType faceDataType) {
        this.data_type = faceDataType;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest setFaceData(g gVar) {
        this.face_data = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest setRecgType(FaceRecognizeType faceRecognizeType) {
        this.recg_type = faceRecognizeType;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest setRetryCount(int i16) {
        this.retry_count = i16;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest setWxbaseReq(g gVar) {
        this.wxbase_req = gVar;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest setWxpayReq(g gVar) {
        this.wxpay_req = gVar;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkFaceRecognizeRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkFaceRecognizeRequest parseFrom(byte[] bArr) {
        return (IlinkFaceRecognizeRequest) super.parseFrom(bArr);
    }
}
