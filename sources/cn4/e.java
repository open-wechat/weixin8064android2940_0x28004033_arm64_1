package cn4;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class e extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f25510d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "cardType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "realAppId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "activityId", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "bulkId", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "ecsJumpInfoBase64", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "ecmsgsignature", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sceneNote", "", 1, false, null)});
        this.f25510d = iAppendAttrs;
        super.set__serialName("ecsInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", 0L, 0L, "", "", ""});
    }

    public void A(String str) {
        super.set(this.f25510d + 1, str);
    }

    public String a() {
        return super.getString(this.f25510d + 6);
    }

    public void h(String str) {
        super.set(this.f25510d + 6, str);
    }

    public long k() {
        return super.getLong(this.f25510d + 2);
    }

    public long m() {
        return super.getLong(this.f25510d + 3);
    }

    public int o() {
        return super.getInteger(this.f25510d + 0);
    }

    public String p() {
        return super.getString(this.f25510d + 5);
    }

    public String r() {
        return super.getString(this.f25510d + 4);
    }

    public String s() {
        return super.getString(this.f25510d + 1);
    }

    public final boolean t() {
        int i16 = this.f25510d;
        return super.getLong(i16 + 3) > 0 && super.getLong(i16 + 2) > 0 && !x8.K0(super.getString(i16 + 1));
    }

    public void u(long j16) {
        super.set(this.f25510d + 2, Long.valueOf(j16));
    }

    public void w(long j16) {
        super.set(this.f25510d + 3, Long.valueOf(j16));
    }

    public void x(int i16) {
        super.set(this.f25510d + 0, Integer.valueOf(i16));
    }

    public void y(String str) {
        super.set(this.f25510d + 5, str);
    }

    public void z(String str) {
        super.set(this.f25510d + 4, str);
    }
}
