package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkFaceRecognizeConfigRequest extends f {
    private static final IlinkFaceRecognizeConfigRequest DEFAULT_INSTANCE = new IlinkFaceRecognizeConfigRequest();
    private g env_data;
    private final boolean[] hasSetFields = new boolean[5];
    private FaceRecognizeType reco_type;
    private int retry_count;
    private int timeout_ms;

    public static IlinkFaceRecognizeConfigRequest create() {
        return new IlinkFaceRecognizeConfigRequest();
    }

    public static IlinkFaceRecognizeConfigRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkFaceRecognizeConfigRequest newBuilder() {
        return new IlinkFaceRecognizeConfigRequest();
    }

    public IlinkFaceRecognizeConfigRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkFaceRecognizeConfigRequest)) {
            return false;
        }
        IlinkFaceRecognizeConfigRequest ilinkFaceRecognizeConfigRequest = (IlinkFaceRecognizeConfigRequest) fVar;
        return oy0.f.a(Integer.valueOf(this.timeout_ms), Integer.valueOf(ilinkFaceRecognizeConfigRequest.timeout_ms)) && oy0.f.a(this.reco_type, ilinkFaceRecognizeConfigRequest.reco_type) && oy0.f.a(this.env_data, ilinkFaceRecognizeConfigRequest.env_data) && oy0.f.a(Integer.valueOf(this.retry_count), Integer.valueOf(ilinkFaceRecognizeConfigRequest.retry_count));
    }

    public g getEnvData() {
        return this.hasSetFields[3] ? this.env_data : g.f181695b;
    }

    public FaceRecognizeType getRecoType() {
        return this.hasSetFields[2] ? this.reco_type : FaceRecognizeType.kFaceRecognizeType_WxPayOnly;
    }

    public int getRetryCount() {
        return this.retry_count;
    }

    public int getTimeoutMs() {
        return this.timeout_ms;
    }

    public boolean hasEnvData() {
        return hasFieldNumber(3);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasRecoType() {
        return hasFieldNumber(2);
    }

    public boolean hasRetryCount() {
        return hasFieldNumber(4);
    }

    public boolean hasTimeoutMs() {
        return hasFieldNumber(1);
    }

    public IlinkFaceRecognizeConfigRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkFaceRecognizeConfigRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.timeout_ms);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.reco_type.value);
            }
            g gVar = this.env_data;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.retry_count);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.timeout_ms) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.reco_type.value);
            }
            g gVar2 = this.env_data;
            if (gVar2 != null && this.hasSetFields[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            return this.hasSetFields[4] ? iE + gl5.a.e(4, this.retry_count) : iE;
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
            this.reco_type = FaceRecognizeType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.env_data = aVar3.d(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.retry_count = aVar3.g(iIntValue);
        this.hasSetFields[4] = true;
        return 0;
    }

    public IlinkFaceRecognizeConfigRequest setEnvData(g gVar) {
        this.env_data = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkFaceRecognizeConfigRequest setRecoType(FaceRecognizeType faceRecognizeType) {
        this.reco_type = faceRecognizeType;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkFaceRecognizeConfigRequest setRetryCount(int i16) {
        this.retry_count = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkFaceRecognizeConfigRequest setTimeoutMs(int i16) {
        this.timeout_ms = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkFaceRecognizeConfigRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkFaceRecognizeConfigRequest parseFrom(byte[] bArr) {
        return (IlinkFaceRecognizeConfigRequest) super.parseFrom(bArr);
    }
}
