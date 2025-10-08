package sn4;

import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d */
    public final int f357628d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "expidstr", "", 1, false, null)});
        this.f357628d = iAppendAttrs;
        super.set__serialName("expinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public String k() {
        return super.getString(this.f357628d + 0);
    }
}
