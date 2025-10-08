package cn4;

/* loaded from: classes6.dex */
public class j extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25514d;

    public j() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "skuimgurl", "", 1, false, null)});
        this.f25514d = iAppendAttrs;
        super.set__serialName("skuinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{""});
    }

    public String k() {
        return super.getString(this.f25514d + 0);
    }
}
