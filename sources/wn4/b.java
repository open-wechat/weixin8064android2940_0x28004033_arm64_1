package wn4;

import gp3.j;

/* loaded from: classes7.dex */
public class b extends j {

    /* renamed from: d */
    public final int f394023d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "refermsg", "", 8, false, g.class, null)});
        this.f394023d = iAppendAttrs;
        super.set__serialName("extcommoninfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public g k() {
        return (g) super.getCustom(this.f394023d + 0);
    }

    public void m(g gVar) {
        super.set(this.f394023d + 0, gVar);
    }
}
