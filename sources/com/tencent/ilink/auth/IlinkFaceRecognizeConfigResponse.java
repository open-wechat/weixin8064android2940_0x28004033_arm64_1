package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkFaceRecognizeConfigResponse extends f {
    private static final IlinkFaceRecognizeConfigResponse DEFAULT_INSTANCE = new IlinkFaceRecognizeConfigResponse();
    private g config_data;
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkFaceRecognizeConfigResponse create() {
        return new IlinkFaceRecognizeConfigResponse();
    }

    public static IlinkFaceRecognizeConfigResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkFaceRecognizeConfigResponse newBuilder() {
        return new IlinkFaceRecognizeConfigResponse();
    }

    public IlinkFaceRecognizeConfigResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkFaceRecognizeConfigResponse) && oy0.f.a(this.config_data, ((IlinkFaceRecognizeConfigResponse) fVar).config_data);
    }

    public g getConfigData() {
        return this.hasSetFields[1] ? this.config_data : g.f181695b;
    }

    public boolean hasConfigData() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public IlinkFaceRecognizeConfigResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkFaceRecognizeConfigResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.config_data;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.config_data;
            if (gVar2 == null || !this.hasSetFields[1]) {
                return 0;
            }
            return 0 + gl5.a.b(1, gVar2);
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
        this.config_data = aVar3.d(iIntValue);
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkFaceRecognizeConfigResponse setConfigData(g gVar) {
        this.config_data = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkFaceRecognizeConfigResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkFaceRecognizeConfigResponse parseFrom(byte[] bArr) {
        return (IlinkFaceRecognizeConfigResponse) super.parseFrom(bArr);
    }
}
