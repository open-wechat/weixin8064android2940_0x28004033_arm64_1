package dn4;

/* loaded from: classes7.dex */
public class p extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215101d;

    public p() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "objectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "objectNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.CONTENT_TYPE, "", 2, false, null)});
        this.f215101d = iAppendAttrs;
        super.set__serialName("megaVideo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, 0});
    }

    public String getObjectNonceId() {
        return super.getString(this.f215101d + 1);
    }

    public int k() {
        return super.getInteger(this.f215101d + 2);
    }

    public String m() {
        return super.getString(this.f215101d + 0);
    }

    public void o(String str) {
        super.set(this.f215101d + 0, str);
    }

    public void p(String str) {
        super.set(this.f215101d + 1, str);
    }
}
