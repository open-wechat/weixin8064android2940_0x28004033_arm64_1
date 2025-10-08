package in4;

import gp3.j;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f271247d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "count", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "item", "", 8, false, c.class, null)});
        this.f271247d = iAppendAttrs;
        super.set__serialName("category");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null});
    }

    public c k() {
        return (c) super.getCustom(this.f271247d + 1);
    }
}
