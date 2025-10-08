package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class WxaRelateBrandInfo extends f {
    public String desc;
    public String icon_url;
    public String title;
    public String username;

    public static final WxaRelateBrandInfo create() {
        return new WxaRelateBrandInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof WxaRelateBrandInfo)) {
            return false;
        }
        WxaRelateBrandInfo wxaRelateBrandInfo = (WxaRelateBrandInfo) fVar;
        return oy0.f.a(this.icon_url, wxaRelateBrandInfo.icon_url) && oy0.f.a(this.title, wxaRelateBrandInfo.title) && oy0.f.a(this.desc, wxaRelateBrandInfo.desc) && oy0.f.a(this.username, wxaRelateBrandInfo.username);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.icon_url;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.title;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.desc;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.username;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.icon_url;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.title;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.desc;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.username;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        WxaRelateBrandInfo wxaRelateBrandInfo = (WxaRelateBrandInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wxaRelateBrandInfo.icon_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wxaRelateBrandInfo.title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wxaRelateBrandInfo.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        wxaRelateBrandInfo.username = aVar3.k(iIntValue);
        return 0;
    }

    public WxaRelateBrandInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public WxaRelateBrandInfo setIcon_url(String str) {
        this.icon_url = str;
        return this;
    }

    public WxaRelateBrandInfo setTitle(String str) {
        this.title = str;
        return this;
    }

    public WxaRelateBrandInfo setUsername(String str) {
        this.username = str;
        return this;
    }
}
