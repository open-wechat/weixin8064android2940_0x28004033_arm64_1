package xn4;

/* loaded from: classes7.dex */
public class u extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425643d;

    public u() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "poiClassifyId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "longitude", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "latitude", "", 5, false, null)});
        this.f425643d = iAppendAttrs;
        super.set__serialName("RecordFinderTopicLocationItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{"", fValueOf, fValueOf});
    }

    public void k(float f16) {
        super.set(this.f425643d + 2, Float.valueOf(f16));
    }

    public void m(float f16) {
        super.set(this.f425643d + 1, Float.valueOf(f16));
    }

    public void o(String str) {
        super.set(this.f425643d + 0, str);
    }
}
