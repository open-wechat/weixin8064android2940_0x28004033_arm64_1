package en4;

import gp3.j;

/* loaded from: classes7.dex */
public class c extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f222256d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "namecard", "", 8, false, d.class, null)});
        this.f222256d = iAppendAttrs;
        super.set__serialName("gamecenter");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public d k() {
        return (d) super.getCustom(this.f222256d + 0);
    }

    public void m(d dVar) {
        super.set(this.f222256d + 0, dVar);
    }
}
