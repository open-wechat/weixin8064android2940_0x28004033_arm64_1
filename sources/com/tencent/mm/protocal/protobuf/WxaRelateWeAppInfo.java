package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class WxaRelateWeAppInfo extends f {
    public String desc;
    public String icon_url;
    public String title;
    public String username;

    public static final WxaRelateWeAppInfo create() {
        return new WxaRelateWeAppInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof WxaRelateWeAppInfo)) {
            return false;
        }
        WxaRelateWeAppInfo wxaRelateWeAppInfo = (WxaRelateWeAppInfo) fVar;
        return oy0.f.a(this.icon_url, wxaRelateWeAppInfo.icon_url) && oy0.f.a(this.title, wxaRelateWeAppInfo.title) && oy0.f.a(this.desc, wxaRelateWeAppInfo.desc) && oy0.f.a(this.username, wxaRelateWeAppInfo.username);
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
        WxaRelateWeAppInfo wxaRelateWeAppInfo = (WxaRelateWeAppInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wxaRelateWeAppInfo.icon_url = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wxaRelateWeAppInfo.title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wxaRelateWeAppInfo.desc = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        wxaRelateWeAppInfo.username = aVar3.k(iIntValue);
        return 0;
    }

    public WxaRelateWeAppInfo setDesc(String str) {
        this.desc = str;
        return this;
    }

    public WxaRelateWeAppInfo setIcon_url(String str) {
        this.icon_url = str;
        return this;
    }

    public WxaRelateWeAppInfo setTitle(String str) {
        this.title = str;
        return this;
    }

    public WxaRelateWeAppInfo setUsername(String str) {
        this.username = str;
        return this;
    }
}
