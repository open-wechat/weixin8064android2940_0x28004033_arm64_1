package dn4;

/* loaded from: classes7.dex */
public class o extends gp3.j {

    /* renamed from: d */
    public final int f215100d;

    public o() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "activityKey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverMaskImageURL", "", 1, false, null)});
        this.f215100d = iAppendAttrs;
        super.set__serialName("instantDiscountActivityExtra");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    public String k() {
        return super.getString(this.f215100d + 0);
    }

    public String m() {
        return super.getString(this.f215100d + 1);
    }

    public void o(String str) {
        super.set(this.f215100d + 0, str);
    }

    public void p(String str) {
        super.set(this.f215100d + 1, str);
    }
}
