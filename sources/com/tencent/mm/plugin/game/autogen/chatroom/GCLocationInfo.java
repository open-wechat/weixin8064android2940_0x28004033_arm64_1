package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class GCLocationInfo extends f {
    public String ad_code;
    public String city;
    public String country;
    public String province;
    public String region;

    public static final GCLocationInfo create() {
        return new GCLocationInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GCLocationInfo)) {
            return false;
        }
        GCLocationInfo gCLocationInfo = (GCLocationInfo) fVar;
        return oy0.f.a(this.province, gCLocationInfo.province) && oy0.f.a(this.country, gCLocationInfo.country) && oy0.f.a(this.city, gCLocationInfo.city) && oy0.f.a(this.ad_code, gCLocationInfo.ad_code) && oy0.f.a(this.region, gCLocationInfo.region);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.province;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.country;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.city;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.ad_code;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.region;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.province;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.country;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.city;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.ad_code;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.region;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        GCLocationInfo gCLocationInfo = (GCLocationInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            gCLocationInfo.province = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            gCLocationInfo.country = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            gCLocationInfo.city = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            gCLocationInfo.ad_code = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        gCLocationInfo.region = aVar3.k(iIntValue);
        return 0;
    }

    public GCLocationInfo setAd_code(String str) {
        this.ad_code = str;
        return this;
    }

    public GCLocationInfo setCity(String str) {
        this.city = str;
        return this;
    }

    public GCLocationInfo setCountry(String str) {
        this.country = str;
        return this;
    }

    public GCLocationInfo setProvince(String str) {
        this.province = str;
        return this;
    }

    public GCLocationInfo setRegion(String str) {
        this.region = str;
        return this;
    }
}
