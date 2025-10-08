package dn4;

/* loaded from: classes7.dex */
public class i extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f215094d;

    public i() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "fromRichPublisher", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "pictureCutRatio", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "pictureCutRatioForFinder", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "richTextJson", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "richTextTitle", "", 1, false, null)});
        this.f215094d = iAppendAttrs;
        super.set__serialName("desc");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{0, fValueOf, fValueOf, null, null});
    }

    public int k() {
        return super.getInteger(this.f215094d + 0);
    }

    public float m() {
        return super.getFloat(this.f215094d + 1);
    }

    public float o() {
        return super.getFloat(this.f215094d + 2);
    }

    public String p() {
        return super.getString(this.f215094d + 3);
    }

    public String r() {
        return super.getString(this.f215094d + 4);
    }

    public void s(int i16) {
        super.set(this.f215094d + 0, Integer.valueOf(i16));
    }

    public void t(float f16) {
        super.set(this.f215094d + 1, Float.valueOf(f16));
    }

    public void u(float f16) {
        super.set(this.f215094d + 2, Float.valueOf(f16));
    }

    public void w(String str) {
        super.set(this.f215094d + 3, str);
    }

    public void x(String str) {
        super.set(this.f215094d + 4, str);
    }
}
