package un4;

/* loaded from: classes6.dex */
public class v extends gp3.j {

    /* renamed from: d */
    public final int f374440d;

    public v() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "appId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "nickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "enterPath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "forwardSceneNote", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "showSourceView", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "versionType", "", 2, false, null)});
        this.f374440d = iAppendAttrs;
        super.set__serialName("wxaInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, 0, 0});
    }

    public String getAppId() {
        return super.getString(this.f374440d + 0);
    }

    public String getIconUrl() {
        return super.getString(this.f374440d + 2);
    }

    public String getNickname() {
        return super.getString(this.f374440d + 1);
    }

    public String k() {
        return super.getString(this.f374440d + 3);
    }

    public String m() {
        return super.getString(this.f374440d + 4);
    }

    public int o() {
        return super.getInteger(this.f374440d + 5);
    }

    public int p() {
        return super.getInteger(this.f374440d + 6);
    }

    public void r(String str) {
        super.set(this.f374440d + 0, str);
    }

    public void s(String str) {
        super.set(this.f374440d + 3, str);
    }

    public void t(String str) {
        super.set(this.f374440d + 4, str);
    }

    public void u(String str) {
        super.set(this.f374440d + 2, str);
    }

    public void w(String str) {
        super.set(this.f374440d + 1, str);
    }

    public void x(int i16) {
        super.set(this.f374440d + 5, Integer.valueOf(i16));
    }

    public void y(int i16) {
        super.set(this.f374440d + 6, Integer.valueOf(i16));
    }
}
