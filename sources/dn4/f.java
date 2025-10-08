package dn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes7.dex */
public class f extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215092d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "finderUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "commodityInStockCount", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liteAppId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liteAppPath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liteAppQuery", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "platformTagURL", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "saleWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lastGMsgID", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "profileTypeWording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "saleWordingExtra", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isWxShop", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "platformIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "brandIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "description", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "backgroundUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "darkModePlatformIconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "reputationInfo", "", 8, false, r.class, null), com.tencent.mm.protobuf.j.e(0, "productImageURLList", "", 1, false, null)});
        this.f215092d = iAppendAttrs;
        super.set__serialName("finderShopWindowShare");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public String getAppId() {
        return super.getString(this.f215092d + 4);
    }

    public String getFinderUsername() {
        return super.getString(this.f215092d + 0);
    }

    public String getNickname() {
        return super.getString(this.f215092d + 2);
    }

    public String getPath() {
        return super.getString(this.f215092d + 5);
    }

    public String k() {
        return super.getString(this.f215092d + 6);
    }

    public String m() {
        return super.getString(this.f215092d + 1);
    }

    public String o() {
        return super.getString(this.f215092d + 3);
    }

    public String p() {
        return super.getString(this.f215092d + 8);
    }

    public String r() {
        return super.getString(this.f215092d + 9);
    }

    public String s() {
        return super.getString(this.f215092d + 10);
    }

    public String t() {
        return super.getString(this.f215092d + 14);
    }

    public String u() {
        return super.getString(this.f215092d + 7);
    }
}
