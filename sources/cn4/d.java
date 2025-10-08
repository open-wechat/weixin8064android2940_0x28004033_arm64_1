package cn4;

/* loaded from: classes7.dex */
public class d extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25509d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "jumpBizType", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "mini_app_info", "", 8, false, h.class, null), com.tencent.mm.protobuf.j.d(0, "lite_app_info", "", 8, false, g.class, null), com.tencent.mm.protobuf.j.d(0, "html5_info", "", 8, false, f.class, null), com.tencent.mm.protobuf.j.d(0, "native_info", "", 8, false, i.class, null)});
        this.f25509d = iAppendAttrs;
        super.set__serialName("jumpinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null, null, null, null});
    }

    public f k() {
        return (f) super.getCustom(this.f25509d + 3);
    }

    public int m() {
        return super.getInteger(this.f25509d + 0);
    }

    public g o() {
        return (g) super.getCustom(this.f25509d + 2);
    }

    public h p() {
        return (h) super.getCustom(this.f25509d + 1);
    }
}
