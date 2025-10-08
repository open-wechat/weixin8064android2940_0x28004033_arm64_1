package in4;

import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f271246d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "category", "", 8, false, b.class, null), com.tencent.mm.protobuf.j.d(0, "template_detail", "", 8, false, d.class, null)});
        this.f271246d = iAppendAttrs;
        super.set__serialName("mmreader");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    public b k() {
        return (b) super.getCustom(this.f271246d + 0);
    }

    public d m() {
        return (d) super.getCustom(this.f271246d + 1);
    }
}
