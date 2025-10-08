package xn4;

/* loaded from: classes7.dex */
public class a extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425615d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "mainTitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subTitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "imgUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "themeId", "", 1, false, null)});
        this.f425615d = iAppendAttrs;
        super.set__serialName("FinderLiveThemeItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", ""});
    }

    public String getHeadImgUrl() {
        return super.getString(this.f425615d + 2);
    }

    public String k() {
        return super.getString(this.f425615d + 0);
    }

    public String m() {
        return super.getString(this.f425615d + 3);
    }

    public void o(String str) {
        super.set(this.f425615d + 2, str);
    }

    public void p(String str) {
        super.set(this.f425615d + 0, str);
    }

    public void r(String str) {
        super.set(this.f425615d + 1, str);
    }

    public void s(String str) {
        super.set(this.f425615d + 3, str);
    }
}
