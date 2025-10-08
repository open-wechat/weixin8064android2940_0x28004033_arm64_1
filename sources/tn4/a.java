package tn4;

import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f366043d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "x", "", 4, false, null), com.tencent.mm.protobuf.j.a(0, "y", "", 4, false, null), com.tencent.mm.protobuf.j.a(0, "scale", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "label", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "poiname", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "infourl", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "maptype", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "poiid", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "isFromPoiList", "", 7, false, null), com.tencent.mm.protobuf.j.a(0, "poiCategoryTips", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "poiBusinessHour", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "poiPhone", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "poiPriceTips", "", 5, false, null), com.tencent.mm.protobuf.j.a(0, "buildingId", "", 1, false, null), com.tencent.mm.protobuf.j.a(0, "floorName", "", 1, false, null)});
        this.f366043d = iAppendAttrs;
        super.set__serialName(oa.b.LOCATION);
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Double dValueOf = Double.valueOf(0.0d);
        super.replaceDefault(iAppendAttrs, new Object[]{dValueOf, dValueOf, 0, null, null, null, null, null, Boolean.FALSE, null, null, null, Float.valueOf(0.0f), null, null});
    }

    public boolean A() {
        return super.getBoolean(this.f366043d + 8);
    }

    public void B(String str) {
        super.set(this.f366043d + 3, str);
    }

    public void C(String str) {
        super.set(this.f366043d + 6, str);
    }

    public void D(String str) {
        super.set(this.f366043d + 7, str);
    }

    public void E(String str) {
        super.set(this.f366043d + 4, str);
    }

    public void G(int i16) {
        super.set(this.f366043d + 2, Integer.valueOf(i16));
    }

    public void H(double d16) {
        super.set(this.f366043d + 0, Double.valueOf(d16));
    }

    public void J(double d16) {
        super.set(this.f366043d + 1, Double.valueOf(d16));
    }

    public String k() {
        return super.getString(this.f366043d + 13);
    }

    public String m() {
        return super.getString(this.f366043d + 14);
    }

    public String o() {
        return super.getString(this.f366043d + 3);
    }

    public String p() {
        return super.getString(this.f366043d + 10);
    }

    public String r() {
        return super.getString(this.f366043d + 9);
    }

    public String s() {
        return super.getString(this.f366043d + 11);
    }

    public float t() {
        return super.getFloat(this.f366043d + 12);
    }

    public String u() {
        return super.getString(this.f366043d + 7);
    }

    public String w() {
        return super.getString(this.f366043d + 4);
    }

    public int x() {
        return super.getInteger(this.f366043d + 2);
    }

    public double y() {
        return super.getDouble(this.f366043d + 0);
    }

    public double z() {
        return super.getDouble(this.f366043d + 1);
    }
}
