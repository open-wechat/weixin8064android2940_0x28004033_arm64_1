package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkDeviceLoginRequest extends f {
    private static final IlinkDeviceLoginRequest DEFAULT_INSTANCE = new IlinkDeviceLoginRequest();
    private int device_auth_type;
    private String device_id;
    private String device_signature;
    private int device_signature_timestamp;
    private int device_signature_version;
    private final boolean[] hasSetFields = new boolean[7];
    private int product_id;

    public static IlinkDeviceLoginRequest create() {
        return new IlinkDeviceLoginRequest();
    }

    public static IlinkDeviceLoginRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkDeviceLoginRequest newBuilder() {
        return new IlinkDeviceLoginRequest();
    }

    public IlinkDeviceLoginRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkDeviceLoginRequest)) {
            return false;
        }
        IlinkDeviceLoginRequest ilinkDeviceLoginRequest = (IlinkDeviceLoginRequest) fVar;
        return oy0.f.a(Integer.valueOf(this.product_id), Integer.valueOf(ilinkDeviceLoginRequest.product_id)) && oy0.f.a(this.device_id, ilinkDeviceLoginRequest.device_id) && oy0.f.a(this.device_signature, ilinkDeviceLoginRequest.device_signature) && oy0.f.a(Integer.valueOf(this.device_auth_type), Integer.valueOf(ilinkDeviceLoginRequest.device_auth_type)) && oy0.f.a(Integer.valueOf(this.device_signature_version), Integer.valueOf(ilinkDeviceLoginRequest.device_signature_version)) && oy0.f.a(Integer.valueOf(this.device_signature_timestamp), Integer.valueOf(ilinkDeviceLoginRequest.device_signature_timestamp));
    }

    public int getDeviceAuthType() {
        return this.device_auth_type;
    }

    public String getDeviceId() {
        return this.hasSetFields[2] ? this.device_id : "";
    }

    public String getDeviceSignature() {
        return this.hasSetFields[3] ? this.device_signature : "";
    }

    public int getDeviceSignatureTimestamp() {
        return this.device_signature_timestamp;
    }

    public int getDeviceSignatureVersion() {
        return this.device_signature_version;
    }

    public int getProductId() {
        return this.product_id;
    }

    public boolean hasDeviceAuthType() {
        return hasFieldNumber(4);
    }

    public boolean hasDeviceId() {
        return hasFieldNumber(2);
    }

    public boolean hasDeviceSignature() {
        return hasFieldNumber(3);
    }

    public boolean hasDeviceSignatureTimestamp() {
        return hasFieldNumber(6);
    }

    public boolean hasDeviceSignatureVersion() {
        return hasFieldNumber(5);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasProductId() {
        return hasFieldNumber(1);
    }

    public IlinkDeviceLoginRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkDeviceLoginRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.product_id);
            }
            String str = this.device_id;
            if (str != null && this.hasSetFields[2]) {
                aVar.j(2, str);
            }
            String str2 = this.device_signature;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.device_auth_type);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.device_signature_version);
            }
            if (this.hasSetFields[6]) {
                aVar.e(6, this.device_signature_timestamp);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.product_id) : 0;
            String str3 = this.device_id;
            if (str3 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.device_signature;
            if (str4 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str4);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.device_auth_type);
            }
            if (this.hasSetFields[5]) {
                iE += gl5.a.e(5, this.device_signature_version);
            }
            return this.hasSetFields[6] ? iE + gl5.a.e(6, this.device_signature_timestamp) : iE;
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
                this.product_id = aVar3.g(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.device_id = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.device_signature = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.device_auth_type = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.device_signature_version = aVar3.g(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.device_signature_timestamp = aVar3.g(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkDeviceLoginRequest setDeviceAuthType(int i16) {
        this.device_auth_type = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkDeviceLoginRequest setDeviceId(String str) {
        this.device_id = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkDeviceLoginRequest setDeviceSignature(String str) {
        this.device_signature = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkDeviceLoginRequest setDeviceSignatureTimestamp(int i16) {
        this.device_signature_timestamp = i16;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkDeviceLoginRequest setDeviceSignatureVersion(int i16) {
        this.device_signature_version = i16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkDeviceLoginRequest setProductId(int i16) {
        this.product_id = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkDeviceLoginRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkDeviceLoginRequest parseFrom(byte[] bArr) {
        return (IlinkDeviceLoginRequest) super.parseFrom(bArr);
    }
}
