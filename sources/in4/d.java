package in4;

import gp3.j;

/* loaded from: classes6.dex */
public class d extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f271249d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "template_show_type", "", 2, false, null)});
        this.f271249d = iAppendAttrs;
        super.set__serialName("template_detail");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0});
    }

    public int k() {
        return super.getInteger(this.f271249d + 0);
    }
}
