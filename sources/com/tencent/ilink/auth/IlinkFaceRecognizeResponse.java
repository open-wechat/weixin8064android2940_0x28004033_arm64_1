package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes14.dex */
public class IlinkFaceRecognizeResponse extends f {
    private static final IlinkFaceRecognizeResponse DEFAULT_INSTANCE = new IlinkFaceRecognizeResponse();
    private final boolean[] hasSetFields = new boolean[4];
    private FaceRecognizeResType pass_type;
    private g wxbase_resp;
    private g wxpay_resp;

    public static IlinkFaceRecognizeResponse create() {
        return new IlinkFaceRecognizeResponse();
    }

    public static IlinkFaceRecognizeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkFaceRecognizeResponse newBuilder() {
        return new IlinkFaceRecognizeResponse();
    }

    public IlinkFaceRecognizeResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkFaceRecognizeResponse)) {
            return false;
        }
        IlinkFaceRecognizeResponse ilinkFaceRecognizeResponse = (IlinkFaceRecognizeResponse) fVar;
        return oy0.f.a(this.wxbase_resp, ilinkFaceRecognizeResponse.wxbase_resp) && oy0.f.a(this.wxpay_resp, ilinkFaceRecognizeResponse.wxpay_resp) && oy0.f.a(this.pass_type, ilinkFaceRecognizeResponse.pass_type);
    }

    public FaceRecognizeResType getPassType() {
        return this.hasSetFields[3] ? this.pass_type : FaceRecognizeResType.kFaceRecognizeTypeRes_Non;
    }

    public g getWxbaseResp() {
        return this.hasSetFields[1] ? this.wxbase_resp : g.f181695b;
    }

    public g getWxpayResp() {
        return this.hasSetFields[2] ? this.wxpay_resp : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasPassType() {
        return hasFieldNumber(3);
    }

    public boolean hasWxbaseResp() {
        return hasFieldNumber(1);
    }

    public boolean hasWxpayResp() {
        return hasFieldNumber(2);
    }

    public IlinkFaceRecognizeResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkFaceRecognizeResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.wxbase_resp;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            g gVar2 = this.wxpay_resp;
            if (gVar2 != null && this.hasSetFields[2]) {
                aVar.b(2, gVar2);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.pass_type.value);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar3 = this.wxbase_resp;
            if (gVar3 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar3);
            }
            g gVar4 = this.wxpay_resp;
            if (gVar4 != null && this.hasSetFields[2]) {
                iB += gl5.a.b(2, gVar4);
            }
            return this.hasSetFields[3] ? iB + gl5.a.e(3, this.pass_type.value) : iB;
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
            this.wxbase_resp = aVar3.d(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.wxpay_resp = aVar3.d(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.pass_type = FaceRecognizeResType.forNumber(aVar3.g(iIntValue));
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkFaceRecognizeResponse setPassType(FaceRecognizeResType faceRecognizeResType) {
        this.pass_type = faceRecognizeResType;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkFaceRecognizeResponse setWxbaseResp(g gVar) {
        this.wxbase_resp = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkFaceRecognizeResponse setWxpayResp(g gVar) {
        this.wxpay_resp = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkFaceRecognizeResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkFaceRecognizeResponse parseFrom(byte[] bArr) {
        return (IlinkFaceRecognizeResponse) super.parseFrom(bArr);
    }
}
