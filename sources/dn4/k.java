package dn4;

/* loaded from: classes6.dex */
public class k extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215096d;

    public k() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "detail", "", 8, false, j.class, null)});
        this.f215096d = iAppendAttrs;
        super.set__serialName("finder");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null});
    }

    public int getType() {
        return super.getInteger(this.f215096d + 0);
    }

    public j k() {
        return (j) super.getCustom(this.f215096d + 1);
    }
}
