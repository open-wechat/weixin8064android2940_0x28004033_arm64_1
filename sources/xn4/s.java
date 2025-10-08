package xn4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes7.dex */
public class s extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425641d;

    public s() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "finderUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "avatar", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "commodityInStockCount", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ConstantsKinda.INTENT_LITEAPP_PATH, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appUsername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "query", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liteAppId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liteAppPath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "liteAppQuery", "", 1, false, null)});
        this.f425641d = iAppendAttrs;
        super.set__serialName("RecordFinderShopWindowShareItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", "", "", "", "", ""});
    }

    public void A(String str) {
        super.set(this.f425641d + 8, str);
    }

    public void B(String str) {
        super.set(this.f425641d + 9, str);
    }

    public void C(String str) {
        super.set(this.f425641d + 10, str);
    }

    public void D(String str) {
        super.set(this.f425641d + 2, str);
    }

    public void E(String str) {
        super.set(this.f425641d + 5, str);
    }

    public void G(String str) {
        super.set(this.f425641d + 7, str);
    }

    public String getAppId() {
        return super.getString(this.f425641d + 4);
    }

    public String getFinderUsername() {
        return super.getString(this.f425641d + 0);
    }

    public String getNickname() {
        return super.getString(this.f425641d + 2);
    }

    public String getPath() {
        return super.getString(this.f425641d + 5);
    }

    public String k() {
        return super.getString(this.f425641d + 6);
    }

    public String m() {
        return super.getString(this.f425641d + 1);
    }

    public String o() {
        return super.getString(this.f425641d + 3);
    }

    public String p() {
        return super.getString(this.f425641d + 8);
    }

    public String r() {
        return super.getString(this.f425641d + 9);
    }

    public String s() {
        return super.getString(this.f425641d + 10);
    }

    public String t() {
        return super.getString(this.f425641d + 7);
    }

    public void u(String str) {
        super.set(this.f425641d + 4, str);
    }

    public void w(String str) {
        super.set(this.f425641d + 6, str);
    }

    public void x(String str) {
        super.set(this.f425641d + 1, str);
    }

    public void y(String str) {
        super.set(this.f425641d + 3, str);
    }

    public void z(String str) {
        super.set(this.f425641d + 0, str);
    }
}
