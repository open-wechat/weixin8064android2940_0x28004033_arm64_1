package xn4;

/* loaded from: classes7.dex */
public class y extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f425647d;

    public y() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "label", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lat", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "lng", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "scale", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "poiname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiCategoryTips", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiBusinessHour", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiPhone", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiPriceTips", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "isFromPoiList", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "buildingId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "floorName", "", 1, false, null)});
        this.f425647d = iAppendAttrs;
        super.set__serialName("RecordLocationItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Double dValueOf = Double.valueOf(0.0d);
        super.replaceDefault(iAppendAttrs, new Object[]{"", dValueOf, dValueOf, 0, "", "", "", "", "", Float.valueOf(0.0f), Boolean.FALSE, "", ""});
    }

    public void A(String str) {
        super.set(this.f425647d + 6, str);
    }

    public void B(String str) {
        super.set(this.f425647d + 4, str);
    }

    public void C(String str) {
        super.set(this.f425647d + 8, str);
    }

    public void D(float f16) {
        super.set(this.f425647d + 9, Float.valueOf(f16));
    }

    public void E(String str) {
        super.set(this.f425647d + 5, str);
    }

    public void G(int i16) {
        super.set(this.f425647d + 3, Integer.valueOf(i16));
    }

    public String getPoiName() {
        return super.getString(this.f425647d + 4);
    }

    public String k() {
        return super.getString(this.f425647d + 0);
    }

    public double m() {
        return super.getDouble(this.f425647d + 1);
    }

    public double o() {
        return super.getDouble(this.f425647d + 2);
    }

    public String p() {
        return super.getString(this.f425647d + 5);
    }

    public int r() {
        return super.getInteger(this.f425647d + 3);
    }

    public void s(String str) {
        super.set(this.f425647d + 11, str);
    }

    public void t(String str) {
        super.set(this.f425647d + 12, str);
    }

    public void u(boolean z16) {
        super.set(this.f425647d + 10, Boolean.valueOf(z16));
    }

    public void w(String str) {
        super.set(this.f425647d + 0, str);
    }

    public void x(double d16) {
        super.set(this.f425647d + 1, Double.valueOf(d16));
    }

    public void y(double d16) {
        super.set(this.f425647d + 2, Double.valueOf(d16));
    }

    public void z(String str) {
        super.set(this.f425647d + 7, str);
    }
}
