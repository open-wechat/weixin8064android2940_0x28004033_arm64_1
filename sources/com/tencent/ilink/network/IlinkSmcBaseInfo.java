package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkSmcBaseInfo extends f {
    private static final IlinkSmcBaseInfo DEFAULT_INSTANCE = new IlinkSmcBaseInfo();
    private String device_brand;
    private String device_model;
    private final boolean[] hasSetFields = new boolean[6];
    private String language_ver;
    private String osname;
    private String osversion;

    public static IlinkSmcBaseInfo create() {
        return new IlinkSmcBaseInfo();
    }

    public static IlinkSmcBaseInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkSmcBaseInfo newBuilder() {
        return new IlinkSmcBaseInfo();
    }

    public IlinkSmcBaseInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkSmcBaseInfo)) {
            return false;
        }
        IlinkSmcBaseInfo ilinkSmcBaseInfo = (IlinkSmcBaseInfo) fVar;
        return oy0.f.a(this.device_model, ilinkSmcBaseInfo.device_model) && oy0.f.a(this.device_brand, ilinkSmcBaseInfo.device_brand) && oy0.f.a(this.osname, ilinkSmcBaseInfo.osname) && oy0.f.a(this.osversion, ilinkSmcBaseInfo.osversion) && oy0.f.a(this.language_ver, ilinkSmcBaseInfo.language_ver);
    }

    public String getDeviceBrand() {
        return this.hasSetFields[2] ? this.device_brand : "";
    }

    public String getDeviceModel() {
        return this.hasSetFields[1] ? this.device_model : "";
    }

    public String getLanguageVer() {
        return this.hasSetFields[5] ? this.language_ver : "";
    }

    public String getOsname() {
        return this.hasSetFields[3] ? this.osname : "";
    }

    public String getOsversion() {
        return this.hasSetFields[4] ? this.osversion : "";
    }

    public boolean hasDeviceBrand() {
        return hasFieldNumber(2);
    }

    public boolean hasDeviceModel() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasLanguageVer() {
        return hasFieldNumber(5);
    }

    public boolean hasOsname() {
        return hasFieldNumber(3);
    }

    public boolean hasOsversion() {
        return hasFieldNumber(4);
    }

    public IlinkSmcBaseInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkSmcBaseInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.device_model;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            String str2 = this.device_brand;
            if (str2 != null && this.hasSetFields[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.osname;
            if (str3 != null && this.hasSetFields[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.osversion;
            if (str4 != null && this.hasSetFields[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.language_ver;
            if (str5 != null && this.hasSetFields[5]) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.device_model;
            if (str6 != null && this.hasSetFields[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.device_brand;
            if (str7 != null && this.hasSetFields[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.osname;
            if (str8 != null && this.hasSetFields[3]) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.osversion;
            if (str9 != null && this.hasSetFields[4]) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.language_ver;
            return (str10 == null || !this.hasSetFields[5]) ? iJ : iJ + gl5.a.j(5, str10);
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
            this.device_model = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.device_brand = aVar3.k(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.osname = aVar3.k(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.osversion = aVar3.k(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.language_ver = aVar3.k(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public IlinkSmcBaseInfo setDeviceBrand(String str) {
        this.device_brand = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkSmcBaseInfo setDeviceModel(String str) {
        this.device_model = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkSmcBaseInfo setLanguageVer(String str) {
        this.language_ver = str;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkSmcBaseInfo setOsname(String str) {
        this.osname = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkSmcBaseInfo setOsversion(String str) {
        this.osversion = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkSmcBaseInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkSmcBaseInfo parseFrom(byte[] bArr) {
        return (IlinkSmcBaseInfo) super.parseFrom(bArr);
    }
}
