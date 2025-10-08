package cn4;

/* loaded from: classes7.dex */
public class c extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25508d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "msgcover", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "boxoutercover", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "boxinnercover", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "normalcover", "", 1, false, null)});
        this.f25508d = iAppendAttrs;
        super.set__serialName("giftcover");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", ""});
    }

    public String k() {
        return super.getString(this.f25508d + 2);
    }

    public String m() {
        return super.getString(this.f25508d + 1);
    }

    public String o() {
        return super.getString(this.f25508d + 0);
    }

    public String p() {
        return super.getString(this.f25508d + 3);
    }
}
