package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkGetLoginQrCodeRequest extends f {
    private static final IlinkGetLoginQrCodeRequest DEFAULT_INSTANCE = new IlinkGetLoginQrCodeRequest();
    private g confirm_business_info;
    private final boolean[] hasSetFields = new boolean[3];
    private int qrcode_verify_scene;

    public static IlinkGetLoginQrCodeRequest create() {
        return new IlinkGetLoginQrCodeRequest();
    }

    public static IlinkGetLoginQrCodeRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkGetLoginQrCodeRequest newBuilder() {
        return new IlinkGetLoginQrCodeRequest();
    }

    public IlinkGetLoginQrCodeRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkGetLoginQrCodeRequest)) {
            return false;
        }
        IlinkGetLoginQrCodeRequest ilinkGetLoginQrCodeRequest = (IlinkGetLoginQrCodeRequest) fVar;
        return oy0.f.a(Integer.valueOf(this.qrcode_verify_scene), Integer.valueOf(ilinkGetLoginQrCodeRequest.qrcode_verify_scene)) && oy0.f.a(this.confirm_business_info, ilinkGetLoginQrCodeRequest.confirm_business_info);
    }

    public g getConfirmBusinessInfo() {
        return this.hasSetFields[2] ? this.confirm_business_info : g.f181695b;
    }

    public int getQrcodeVerifyScene() {
        return this.qrcode_verify_scene;
    }

    public boolean hasConfirmBusinessInfo() {
        return hasFieldNumber(2);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasQrcodeVerifyScene() {
        return hasFieldNumber(1);
    }

    public IlinkGetLoginQrCodeRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkGetLoginQrCodeRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.qrcode_verify_scene);
            }
            g gVar = this.confirm_business_info;
            if (gVar != null && this.hasSetFields[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.qrcode_verify_scene) : 0;
            g gVar2 = this.confirm_business_info;
            return (gVar2 == null || !this.hasSetFields[2]) ? iE : iE + gl5.a.b(2, gVar2);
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
            this.qrcode_verify_scene = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.confirm_business_info = aVar3.d(iIntValue);
        this.hasSetFields[2] = true;
        return 0;
    }

    public IlinkGetLoginQrCodeRequest setConfirmBusinessInfo(g gVar) {
        this.confirm_business_info = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkGetLoginQrCodeRequest setQrcodeVerifyScene(int i16) {
        this.qrcode_verify_scene = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkGetLoginQrCodeRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkGetLoginQrCodeRequest parseFrom(byte[] bArr) {
        return (IlinkGetLoginQrCodeRequest) super.parseFrom(bArr);
    }
}
