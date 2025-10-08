package dn4;

/* loaded from: classes7.dex */
public class n extends gp3.j {

    /* renamed from: d */
    public final int f215099d;

    public n() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "coverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "height", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "width", "", 5, false, null)});
        this.f215099d = iAppendAttrs;
        super.set__serialName("media");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{null, fValueOf, fValueOf});
    }

    public String getCoverUrl() {
        return super.getString(this.f215099d + 0);
    }

    public float getHeight() {
        return super.getFloat(this.f215099d + 1);
    }

    public float getWidth() {
        return super.getFloat(this.f215099d + 2);
    }

    public void k(String str) {
        super.set(this.f215099d + 0, str);
    }

    public void m(float f16) {
        super.set(this.f215099d + 1, Float.valueOf(f16));
    }

    public void o(float f16) {
        super.set(this.f215099d + 2, Float.valueOf(f16));
    }
}
