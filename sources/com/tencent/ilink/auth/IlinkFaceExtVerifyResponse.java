package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkFaceExtVerifyResponse extends f {
    private static final IlinkFaceExtVerifyResponse DEFAULT_INSTANCE = new IlinkFaceExtVerifyResponse();
    private g business_resp;
    private final boolean[] hasSetFields = new boolean[4];
    private FaceRecognizeResType pass_type;
    private FaceExtVerifyType type;

    public static IlinkFaceExtVerifyResponse create() {
        return new IlinkFaceExtVerifyResponse();
    }

    public static IlinkFaceExtVerifyResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkFaceExtVerifyResponse newBuilder() {
        return new IlinkFaceExtVerifyResponse();
    }

    public IlinkFaceExtVerifyResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkFaceExtVerifyResponse)) {
            return false;
        }
        IlinkFaceExtVerifyResponse ilinkFaceExtVerifyResponse = (IlinkFaceExtVerifyResponse) fVar;
        return oy0.f.a(this.type, ilinkFaceExtVerifyResponse.type) && oy0.f.a(this.pass_type, ilinkFaceExtVerifyResponse.pass_type) && oy0.f.a(this.business_resp, ilinkFaceExtVerifyResponse.business_resp);
    }

    public g getBusinessResp() {
        return this.hasSetFields[3] ? this.business_resp : g.f181695b;
    }

    public FaceRecognizeResType getPassType() {
        return this.hasSetFields[2] ? this.pass_type : FaceRecognizeResType.kFaceRecognizeTypeRes_Non;
    }

    public FaceExtVerifyType getType() {
        return this.hasSetFields[1] ? this.type : FaceExtVerifyType.kFaceExtVerifyType_WxBase_Begin;
    }

    public boolean hasBusinessResp() {
        return hasFieldNumber(3);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasPassType() {
        return hasFieldNumber(2);
    }

    public boolean hasType() {
        return hasFieldNumber(1);
    }

    public IlinkFaceExtVerifyResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkFaceExtVerifyResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.type.value);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.pass_type.value);
            }
            g gVar = this.business_resp;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.type.value) : 0;
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.pass_type.value);
            }
            g gVar2 = this.business_resp;
            return (gVar2 == null || !this.hasSetFields[3]) ? iE : iE + gl5.a.b(3, gVar2);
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
            this.type = FaceExtVerifyType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.pass_type = FaceRecognizeResType.forNumber(aVar3.g(iIntValue));
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.business_resp = aVar3.d(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkFaceExtVerifyResponse setBusinessResp(g gVar) {
        this.business_resp = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkFaceExtVerifyResponse setPassType(FaceRecognizeResType faceRecognizeResType) {
        this.pass_type = faceRecognizeResType;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkFaceExtVerifyResponse setType(FaceExtVerifyType faceExtVerifyType) {
        this.type = faceExtVerifyType;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkFaceExtVerifyResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkFaceExtVerifyResponse parseFrom(byte[] bArr) {
        return (IlinkFaceExtVerifyResponse) super.parseFrom(bArr);
    }
}
