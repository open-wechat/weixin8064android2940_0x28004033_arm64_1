package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkAppLoginInfo extends f {
    private static final IlinkAppLoginInfo DEFAULT_INSTANCE = new IlinkAppLoginInfo();
    private g auth_code;
    private String client_info;
    private final boolean[] hasSetFields = new boolean[5];
    private int session_module_type;
    private int session_type;

    public static IlinkAppLoginInfo create() {
        return new IlinkAppLoginInfo();
    }

    public static IlinkAppLoginInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAppLoginInfo newBuilder() {
        return new IlinkAppLoginInfo();
    }

    public IlinkAppLoginInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkAppLoginInfo)) {
            return false;
        }
        IlinkAppLoginInfo ilinkAppLoginInfo = (IlinkAppLoginInfo) fVar;
        return oy0.f.a(this.auth_code, ilinkAppLoginInfo.auth_code) && oy0.f.a(Integer.valueOf(this.session_type), Integer.valueOf(ilinkAppLoginInfo.session_type)) && oy0.f.a(Integer.valueOf(this.session_module_type), Integer.valueOf(ilinkAppLoginInfo.session_module_type)) && oy0.f.a(this.client_info, ilinkAppLoginInfo.client_info);
    }

    public g getAuthCode() {
        return this.hasSetFields[1] ? this.auth_code : g.f181695b;
    }

    public String getClientInfo() {
        return this.hasSetFields[4] ? this.client_info : "";
    }

    public int getSessionModuleType() {
        return this.session_module_type;
    }

    public int getSessionType() {
        return this.session_type;
    }

    public boolean hasAuthCode() {
        return hasFieldNumber(1);
    }

    public boolean hasClientInfo() {
        return hasFieldNumber(4);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasSessionModuleType() {
        return hasFieldNumber(3);
    }

    public boolean hasSessionType() {
        return hasFieldNumber(2);
    }

    public IlinkAppLoginInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAppLoginInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            g gVar = this.auth_code;
            if (gVar != null && this.hasSetFields[1]) {
                aVar.b(1, gVar);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.session_type);
            }
            if (this.hasSetFields[3]) {
                aVar.e(3, this.session_module_type);
            }
            String str = this.client_info;
            if (str != null && this.hasSetFields[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            g gVar2 = this.auth_code;
            if (gVar2 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.b(1, gVar2);
            }
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.session_type);
            }
            if (this.hasSetFields[3]) {
                iE += gl5.a.e(3, this.session_module_type);
            }
            String str2 = this.client_info;
            return (str2 == null || !this.hasSetFields[4]) ? iE : iE + gl5.a.j(4, str2);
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
            this.auth_code = aVar3.d(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.session_type = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.session_module_type = aVar3.g(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.client_info = aVar3.k(iIntValue);
        this.hasSetFields[4] = true;
        return 0;
    }

    public IlinkAppLoginInfo setAuthCode(g gVar) {
        this.auth_code = gVar;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAppLoginInfo setClientInfo(String str) {
        this.client_info = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkAppLoginInfo setSessionModuleType(int i16) {
        this.session_module_type = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkAppLoginInfo setSessionType(int i16) {
        this.session_type = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkAppLoginInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAppLoginInfo parseFrom(byte[] bArr) {
        return (IlinkAppLoginInfo) super.parseFrom(bArr);
    }
}
