package dn4;

import xn4.v;

/* loaded from: classes6.dex */
public class j extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215095d;

    public j() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "finderTopic", "", 8, false, v.class, null)});
        this.f215095d = iAppendAttrs;
        super.set__serialName("detail");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public v k() {
        return (v) super.getCustom(this.f215095d + 0);
    }
}
