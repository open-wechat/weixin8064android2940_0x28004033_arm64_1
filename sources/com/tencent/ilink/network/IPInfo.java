package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class IPInfo extends f {
    private static final IPInfo DEFAULT_INSTANCE = new IPInfo();
    private final boolean[] hasSetFields = new boolean[4];
    private String ipv4;
    private String ipv6;
    private int type;

    public static IPInfo create() {
        return new IPInfo();
    }

    public static IPInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IPInfo newBuilder() {
        return new IPInfo();
    }

    public IPInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IPInfo)) {
            return false;
        }
        IPInfo iPInfo = (IPInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.type), Integer.valueOf(iPInfo.type)) && oy0.f.a(this.ipv4, iPInfo.ipv4) && oy0.f.a(this.ipv6, iPInfo.ipv6);
    }

    public String getIpv4() {
        return this.hasSetFields[2] ? this.ipv4 : "";
    }

    public String getIpv6() {
        return this.hasSetFields[3] ? this.ipv6 : "";
    }

    public int getType() {
        return this.type;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIpv4() {
        return hasFieldNumber(2);
    }

    public boolean hasIpv6() {
        return hasFieldNumber(3);
    }

    public boolean hasType() {
        return hasFieldNumber(1);
    }

    public IPInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IPInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.e(1, this.type);
            }
            String str = this.ipv4;
            if (str != null && this.hasSetFields[2]) {
                aVar.j(2, str);
            }
            String str2 = this.ipv6;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = this.hasSetFields[1] ? 0 + gl5.a.e(1, this.type) : 0;
            String str3 = this.ipv4;
            if (str3 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.ipv6;
            return (str4 == null || !this.hasSetFields[3]) ? iE : iE + gl5.a.j(3, str4);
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
            this.type = aVar3.g(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.ipv4 = aVar3.k(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.ipv6 = aVar3.k(iIntValue);
        this.hasSetFields[3] = true;
        return 0;
    }

    public IPInfo setIpv4(String str) {
        this.ipv4 = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IPInfo setIpv6(String str) {
        this.ipv6 = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IPInfo setType(int i16) {
        this.type = i16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IPInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IPInfo parseFrom(byte[] bArr) {
        return (IPInfo) super.parseFrom(bArr);
    }
}
