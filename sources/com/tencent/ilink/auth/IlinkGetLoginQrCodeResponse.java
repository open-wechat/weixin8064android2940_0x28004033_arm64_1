package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkGetLoginQrCodeResponse extends f {
    private static final IlinkGetLoginQrCodeResponse DEFAULT_INSTANCE = new IlinkGetLoginQrCodeResponse();
    private final boolean[] hasSetFields = new boolean[2];
    private String path;

    public static IlinkGetLoginQrCodeResponse create() {
        return new IlinkGetLoginQrCodeResponse();
    }

    public static IlinkGetLoginQrCodeResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkGetLoginQrCodeResponse newBuilder() {
        return new IlinkGetLoginQrCodeResponse();
    }

    public IlinkGetLoginQrCodeResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkGetLoginQrCodeResponse) && oy0.f.a(this.path, ((IlinkGetLoginQrCodeResponse) fVar).path);
    }

    public String getPath() {
        return this.hasSetFields[1] ? this.path : "";
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasPath() {
        return hasFieldNumber(1);
    }

    public IlinkGetLoginQrCodeResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkGetLoginQrCodeResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.path;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.path;
            if (str2 == null || !this.hasSetFields[1]) {
                return 0;
            }
            return 0 + gl5.a.j(1, str2);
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
        if (iIntValue != 1) {
            return -1;
        }
        this.path = aVar3.k(iIntValue);
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkGetLoginQrCodeResponse setPath(String str) {
        this.path = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkGetLoginQrCodeResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkGetLoginQrCodeResponse parseFrom(byte[] bArr) {
        return (IlinkGetLoginQrCodeResponse) super.parseFrom(bArr);
    }
}
