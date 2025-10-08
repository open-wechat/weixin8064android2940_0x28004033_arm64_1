package com.tencent.ilink.base;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkAuthConfig extends f {
    private static final IlinkAuthConfig DEFAULT_INSTANCE = new IlinkAuthConfig();
    private final boolean[] hasSetFields = new boolean[7];
    private String ilink_id;
    private String ilink_sn;
    private String ilink_token;
    private String ios_idfa;
    private int session_module_type;
    private int session_type;

    public static IlinkAuthConfig create() {
        return new IlinkAuthConfig();
    }

    public static IlinkAuthConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAuthConfig newBuilder() {
        return new IlinkAuthConfig();
    }

    public IlinkAuthConfig build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkAuthConfig)) {
            return false;
        }
        IlinkAuthConfig ilinkAuthConfig = (IlinkAuthConfig) fVar;
        return oy0.f.a(this.ilink_sn, ilinkAuthConfig.ilink_sn) && oy0.f.a(this.ilink_id, ilinkAuthConfig.ilink_id) && oy0.f.a(this.ilink_token, ilinkAuthConfig.ilink_token) && oy0.f.a(Integer.valueOf(this.session_type), Integer.valueOf(ilinkAuthConfig.session_type)) && oy0.f.a(Integer.valueOf(this.session_module_type), Integer.valueOf(ilinkAuthConfig.session_module_type)) && oy0.f.a(this.ios_idfa, ilinkAuthConfig.ios_idfa);
    }

    public String getIlinkId() {
        return this.hasSetFields[2] ? this.ilink_id : "";
    }

    public String getIlinkSn() {
        return this.hasSetFields[1] ? this.ilink_sn : "";
    }

    public String getIlinkToken() {
        return this.hasSetFields[3] ? this.ilink_token : "";
    }

    public String getIosIdfa() {
        return this.hasSetFields[6] ? this.ios_idfa : "";
    }

    public int getSessionModuleType() {
        return this.session_module_type;
    }

    public int getSessionType() {
        return this.session_type;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkId() {
        return hasFieldNumber(2);
    }

    public boolean hasIlinkSn() {
        return hasFieldNumber(1);
    }

    public boolean hasIlinkToken() {
        return hasFieldNumber(3);
    }

    public boolean hasIosIdfa() {
        return hasFieldNumber(6);
    }

    public boolean hasSessionModuleType() {
        return hasFieldNumber(5);
    }

    public boolean hasSessionType() {
        return hasFieldNumber(4);
    }

    public IlinkAuthConfig mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAuthConfig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.ilink_sn;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            String str2 = this.ilink_id;
            if (str2 != null && this.hasSetFields[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.ilink_token;
            if (str3 != null && this.hasSetFields[3]) {
                aVar.j(3, str3);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.session_type);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.session_module_type);
            }
            String str4 = this.ios_idfa;
            if (str4 != null && this.hasSetFields[6]) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.ilink_sn;
            if (str5 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.ilink_id;
            if (str6 != null && this.hasSetFields[2]) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.ilink_token;
            if (str7 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str7);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.session_type);
            }
            if (this.hasSetFields[5]) {
                iE += gl5.a.e(5, this.session_module_type);
            }
            String str8 = this.ios_idfa;
            return (str8 == null || !this.hasSetFields[6]) ? iE : iE + gl5.a.j(6, str8);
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
                this.ilink_sn = aVar3.k(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.ilink_id = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.ilink_token = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.session_type = aVar3.g(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.session_module_type = aVar3.g(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.ios_idfa = aVar3.k(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkAuthConfig setIlinkId(String str) {
        this.ilink_id = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkAuthConfig setIlinkSn(String str) {
        this.ilink_sn = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAuthConfig setIlinkToken(String str) {
        this.ilink_token = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkAuthConfig setIosIdfa(String str) {
        this.ios_idfa = str;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkAuthConfig setSessionModuleType(int i16) {
        this.session_module_type = i16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkAuthConfig setSessionType(int i16) {
        this.session_type = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkAuthConfig mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAuthConfig parseFrom(byte[] bArr) {
        return (IlinkAuthConfig) super.parseFrom(bArr);
    }
}
