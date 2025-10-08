package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkC2CHostIpMap extends f {
    private static final IlinkC2CHostIpMap DEFAULT_INSTANCE = new IlinkC2CHostIpMap();
    private final boolean[] hasSetFields = new boolean[4];
    private g host;

    /* renamed from: ip, reason: collision with root package name */
    private g f202334ip;
    private int port;

    public static IlinkC2CHostIpMap create() {
        return new IlinkC2CHostIpMap();
    }

    public static IlinkC2CHostIpMap getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkC2CHostIpMap newBuilder() {
        return new IlinkC2CHostIpMap();
    }

    public IlinkC2CHostIpMap build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkC2CHostIpMap)) {
            return false;
        }
        IlinkC2CHostIpMap ilinkC2CHostIpMap = (IlinkC2CHostIpMap) fVar;
        return oy0.f.a(this.host, ilinkC2CHostIpMap.host) && oy0.f.a(this.f202334ip, ilinkC2CHostIpMap.f202334ip) && oy0.f.a(Integer.valueOf(this.port), Integer.valueOf(ilinkC2CHostIpMap.port));
    }

    public g getHost() {
        return this.hasSetFields[1] ? this.host : g.f181695b;
    }

    public g getIp() {
        return this.hasSetFields[2] ? this.f202334ip : g.f181695b;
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

    public boolean hasIp() {
        return hasFieldNumber(2);
    }

    public boolean hasPort() {
        return hasFieldNumber(3);
    }

    public IlinkC2CHostIpMap mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkC2CHostIpMap();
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
            g gVar2 = this.f202334ip;
            if (gVar2 != null && this.hasSetFields[2]) {
                aVar.b(2, gVar2);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.port);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar3 = this.host;
            if (gVar3 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.b(1, gVar3);
            }
            g gVar4 = this.f202334ip;
            if (gVar4 != null && this.hasSetFields[2]) {
                iB += gl5.a.b(2, gVar4);
            }
            return this.hasSetFields[3] ? iB + gl5.a.e(3, this.port) : iB;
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
        if (iIntValue == 2) {
            this.f202334ip = aVar3.d(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.port = aVar3.g(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public IlinkC2CHostIpMap setHost(g gVar) {
        this.host = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkC2CHostIpMap setIp(g gVar) {
        this.f202334ip = gVar;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkC2CHostIpMap setPort(int i16) {
        this.port = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkC2CHostIpMap mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkC2CHostIpMap parseFrom(byte[] bArr) {
        return (IlinkC2CHostIpMap) super.parseFrom(bArr);
    }
}
