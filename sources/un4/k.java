package un4;

/* loaded from: classes6.dex */
public class k extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f374432d;

    public k() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "imgSourceUrl", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "wxaInfo", "", 8, false, v.class, null), com.tencent.mm.protobuf.j.d(0, "imgSourceInfo", "", 8, false, j.class, null)});
        this.f374432d = iAppendAttrs;
        super.set__serialName("ImgSourceStructInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null});
    }

    public j k() {
        return (j) super.getCustom(this.f374432d + 2);
    }

    public String m() {
        return super.getString(this.f374432d + 0);
    }

    public v o() {
        return (v) super.getCustom(this.f374432d + 1);
    }

    public void p(j jVar) {
        super.set(this.f374432d + 2, jVar);
    }
}
