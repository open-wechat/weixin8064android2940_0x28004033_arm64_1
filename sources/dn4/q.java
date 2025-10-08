package dn4;

/* loaded from: classes7.dex */
public class q extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215102d;

    public q() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "content", "", 8, false, h.class, null)});
        this.f215102d = iAppendAttrs;
        super.set__serialName("newlifeShareExtInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public h k() {
        return (h) super.getCustom(this.f215102d + 0);
    }

    public void m(h hVar) {
        super.set(this.f215102d + 0, hVar);
    }
}
