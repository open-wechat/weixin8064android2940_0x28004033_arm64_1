package un4;

/* loaded from: classes7.dex */
public class e extends gp3.j {

    /* renamed from: d */
    public final int f374429d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "imageId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "articleUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "itemShowType", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "bizuin", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "mid", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "idx", "", 3, false, null)});
        this.f374429d = iAppendAttrs;
        super.set__serialName("mpInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null});
    }

    public String k() {
        return super.getString(this.f374429d + 1);
    }

    public Long m() {
        return super.getLongWrapper(this.f374429d + 3);
    }

    public Long o() {
        return super.getLongWrapper(this.f374429d + 5);
    }

    public String p() {
        return super.getString(this.f374429d + 0);
    }

    public Long r() {
        return super.getLongWrapper(this.f374429d + 2);
    }

    public Long s() {
        return super.getLongWrapper(this.f374429d + 4);
    }

    public void t(String str) {
        super.set(this.f374429d + 1, str);
    }

    public void u(Long l16) {
        super.set(this.f374429d + 3, l16);
    }

    public void w(Long l16) {
        super.set(this.f374429d + 5, l16);
    }

    public void x(String str) {
        super.set(this.f374429d + 0, str);
    }

    public void y(Long l16) {
        super.set(this.f374429d + 2, l16);
    }

    public void z(Long l16) {
        super.set(this.f374429d + 4, l16);
    }
}
