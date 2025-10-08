package com.tencent.wechat.aff;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkNetProxyInfo extends f {
    private static final IlinkNetProxyInfo DEFAULT_INSTANCE = new IlinkNetProxyInfo();
    private final boolean[] hasSetFields = new boolean[6];

    /* renamed from: ip, reason: collision with root package name */
    private String f202336ip;
    private g password;
    private int port;
    private int proxytype;
    private g username;

    public static IlinkNetProxyInfo create() {
        return new IlinkNetProxyInfo();
    }

    public static IlinkNetProxyInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkNetProxyInfo newBuilder() {
        return new IlinkNetProxyInfo();
    }

    public IlinkNetProxyInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkNetProxyInfo)) {
            return false;
        }
        IlinkNetProxyInfo ilinkNetProxyInfo = (IlinkNetProxyInfo) fVar;
        return oy0.f.a(this.f202336ip, ilinkNetProxyInfo.f202336ip) && oy0.f.a(Integer.valueOf(this.port), Integer.valueOf(ilinkNetProxyInfo.port)) && oy0.f.a(this.username, ilinkNetProxyInfo.username) && oy0.f.a(this.password, ilinkNetProxyInfo.password) && oy0.f.a(Integer.valueOf(this.proxytype), Integer.valueOf(ilinkNetProxyInfo.proxytype));
    }

    public String getIp() {
        return this.hasSetFields[1] ? this.f202336ip : "";
    }

    public g getPassword() {
        return this.hasSetFields[4] ? this.password : g.f181695b;
    }

    public int getPort() {
        return this.port;
    }

    public int getProxytype() {
        return this.proxytype;
    }

    public g getUsername() {
        return this.hasSetFields[3] ? this.username : g.f181695b;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIp() {
        return hasFieldNumber(1);
    }

    public boolean hasPassword() {
        return hasFieldNumber(4);
    }

    public boolean hasPort() {
        return hasFieldNumber(2);
    }

    public boolean hasProxytype() {
        return hasFieldNumber(5);
    }

    public boolean hasUsername() {
        return hasFieldNumber(3);
    }

    public IlinkNetProxyInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkNetProxyInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.f202336ip;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.port);
            }
            g gVar = this.username;
            if (gVar != null && this.hasSetFields[3]) {
                aVar.b(3, gVar);
            }
            g gVar2 = this.password;
            if (gVar2 != null && this.hasSetFields[4]) {
                aVar.b(4, gVar2);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.proxytype);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f202336ip;
            if (str2 != null && this.hasSetFields[1]) {
                iB = 0 + gl5.a.j(1, str2);
            }
            if (this.hasSetFields[2]) {
                iB += gl5.a.e(2, this.port);
            }
            g gVar3 = this.username;
            if (gVar3 != null && this.hasSetFields[3]) {
                iB += gl5.a.b(3, gVar3);
            }
            g gVar4 = this.password;
            if (gVar4 != null && this.hasSetFields[4]) {
                iB += gl5.a.b(4, gVar4);
            }
            return this.hasSetFields[5] ? iB + gl5.a.e(5, this.proxytype) : iB;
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
            this.f202336ip = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.port = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.username = aVar3.d(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.password = aVar3.d(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.proxytype = aVar3.g(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkNetProxyInfo setIp(String str) {
        this.f202336ip = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkNetProxyInfo setPassword(g gVar) {
        this.password = gVar;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkNetProxyInfo setPort(int i16) {
        this.port = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkNetProxyInfo setProxytype(int i16) {
        this.proxytype = i16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkNetProxyInfo setUsername(g gVar) {
        this.username = gVar;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkNetProxyInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkNetProxyInfo parseFrom(byte[] bArr) {
        return (IlinkNetProxyInfo) super.parseFrom(bArr);
    }
}
