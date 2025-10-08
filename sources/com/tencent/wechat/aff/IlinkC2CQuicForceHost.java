package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CQuicForceHost extends f {
    private static final IlinkC2CQuicForceHost DEFAULT_INSTANCE = new IlinkC2CQuicForceHost();
    private final boolean[] hasSetFields = new boolean[3];
    private g host;
    private int port;

    public static IlinkC2CQuicForceHost create() {
        return new IlinkC2CQuicForceHost();
    }

    public static IlinkC2CQuicForceHost getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CQuicForceHost newBuilder() {
        return new IlinkC2CQuicForceHost();
    }

    public IlinkC2CQuicForceHost build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CQuicForceHost)) {
            return false;
        }
        IlinkC2CQuicForceHost ilinkC2CQuicForceHost = (IlinkC2CQuicForceHost) fVar;
        return oy0.f.a(this.host, ilinkC2CQuicForceHost.host) && oy0.f.a(Integer.valueOf(this.port), Integer.valueOf(ilinkC2CQuicForceHost.port));
    }

    public g getHost() {
        return this.hasSetFields[1] ? this.host : g.f181695b;
    }

    public int getPort() {
        return this.port;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasHost() {
        return hasFieldNumber(1);
    }

    public boolean hasPort() {
        return hasFieldNumber(2);
    }

    public IlinkC2CQuicForceHost mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CQuicForceHost();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.host;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.port);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.host;
            if (gVar2 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar2);
            }
            return this.hasSetFields[2] ? iB + gl5.a.e(2, this.port) : iB;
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
            this.host = aVar3.d(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.port = aVar3.g(iIntValue);
        this.hasSetFields[2] = true;
        return 0;
    }

    public IlinkC2CQuicForceHost setHost(g gVar) {
        this.host = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CQuicForceHost setPort(int i16) {
        this.port = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CQuicForceHost mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CQuicForceHost parseFrom(byte[] bArr) {
        return (IlinkC2CQuicForceHost) super.parseFrom(bArr);
    }
}
