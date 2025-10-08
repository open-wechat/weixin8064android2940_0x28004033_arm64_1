package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class TdiInitParameter extends f {
    private static final TdiInitParameter DEFAULT_INSTANCE = new TdiInitParameter();
    private String app_dir;
    private final boolean[] hasSetFields = new boolean[9];
    private String ilink_id;
    private int ilink_product_id;
    private String ilink_sn;
    private String ilink_token;
    private String ios_idfa;
    private int session_module_type;
    private int session_type;

    public static TdiInitParameter create() {
        return new TdiInitParameter();
    }

    public static TdiInitParameter getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static TdiInitParameter newBuilder() {
        return new TdiInitParameter();
    }

    public TdiInitParameter build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TdiInitParameter)) {
            return false;
        }
        TdiInitParameter tdiInitParameter = (TdiInitParameter) fVar;
        return oy0.f.a(this.app_dir, tdiInitParameter.app_dir) && oy0.f.a(Integer.valueOf(this.ilink_product_id), Integer.valueOf(tdiInitParameter.ilink_product_id)) && oy0.f.a(this.ilink_sn, tdiInitParameter.ilink_sn) && oy0.f.a(this.ilink_id, tdiInitParameter.ilink_id) && oy0.f.a(this.ilink_token, tdiInitParameter.ilink_token) && oy0.f.a(this.ios_idfa, tdiInitParameter.ios_idfa) && oy0.f.a(Integer.valueOf(this.session_type), Integer.valueOf(tdiInitParameter.session_type)) && oy0.f.a(Integer.valueOf(this.session_module_type), Integer.valueOf(tdiInitParameter.session_module_type));
    }

    public String getAppDir() {
        return this.hasSetFields[1] ? this.app_dir : "";
    }

    public String getIlinkId() {
        return this.hasSetFields[4] ? this.ilink_id : "";
    }

    public int getIlinkProductId() {
        return this.ilink_product_id;
    }

    public String getIlinkSn() {
        return this.hasSetFields[3] ? this.ilink_sn : "";
    }

    public String getIlinkToken() {
        return this.hasSetFields[5] ? this.ilink_token : "";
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

    public boolean hasAppDir() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkId() {
        return hasFieldNumber(4);
    }

    public boolean hasIlinkProductId() {
        return hasFieldNumber(2);
    }

    public boolean hasIlinkSn() {
        return hasFieldNumber(3);
    }

    public boolean hasIlinkToken() {
        return hasFieldNumber(5);
    }

    public boolean hasIosIdfa() {
        return hasFieldNumber(6);
    }

    public boolean hasSessionModuleType() {
        return hasFieldNumber(8);
    }

    public boolean hasSessionType() {
        return hasFieldNumber(7);
    }

    public TdiInitParameter mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new TdiInitParameter();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.app_dir;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.ilink_product_id);
            }
            String str2 = this.ilink_sn;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.ilink_id;
            if (str3 != null && this.hasSetFields[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.ilink_token;
            if (str4 != null && this.hasSetFields[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.ios_idfa;
            if (str5 != null && this.hasSetFields[6]) {
                aVar.j(6, str5);
            }
            if (this.hasSetFields[7]) {
                aVar.e(7, this.session_type);
            }
            if (this.hasSetFields[8]) {
                aVar.e(8, this.session_module_type);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.app_dir;
            if (str6 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.ilink_product_id);
            }
            String str7 = this.ilink_sn;
            if (str7 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.ilink_id;
            if (str8 != null && this.hasSetFields[4]) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.ilink_token;
            if (str9 != null && this.hasSetFields[5]) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.ios_idfa;
            if (str10 != null && this.hasSetFields[6]) {
                iE += gl5.a.j(6, str10);
            }
            if (this.hasSetFields[7]) {
                iE += gl5.a.e(7, this.session_type);
            }
            return this.hasSetFields[8] ? iE + gl5.a.e(8, this.session_module_type) : iE;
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
                this.app_dir = aVar3.k(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.ilink_product_id = aVar3.g(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.ilink_sn = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.ilink_id = aVar3.k(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.ilink_token = aVar3.k(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.ios_idfa = aVar3.k(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.session_type = aVar3.g(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.session_module_type = aVar3.g(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    public TdiInitParameter setAppDir(String str) {
        this.app_dir = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public TdiInitParameter setIlinkId(String str) {
        this.ilink_id = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public TdiInitParameter setIlinkProductId(int i16) {
        this.ilink_product_id = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public TdiInitParameter setIlinkSn(String str) {
        this.ilink_sn = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public TdiInitParameter setIlinkToken(String str) {
        this.ilink_token = str;
        this.hasSetFields[5] = true;
        return this;
    }

    public TdiInitParameter setIosIdfa(String str) {
        this.ios_idfa = str;
        this.hasSetFields[6] = true;
        return this;
    }

    public TdiInitParameter setSessionModuleType(int i16) {
        this.session_module_type = i16;
        this.hasSetFields[8] = true;
        return this;
    }

    public TdiInitParameter setSessionType(int i16) {
        this.session_type = i16;
        this.hasSetFields[7] = true;
        return this;
    }

    public TdiInitParameter mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public TdiInitParameter parseFrom(byte[] bArr) {
        return (TdiInitParameter) super.parseFrom(bArr);
    }
}
