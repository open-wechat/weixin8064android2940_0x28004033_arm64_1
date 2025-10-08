package vn4;

import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f385094d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "hit_white_uin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "touchex_delay_confirm", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "accinfo_random_strike", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "accinfo_clear_strike", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "expired_duration", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "device_uuid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "forced_strike", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "intercept_stack", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "evil_pkg", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "screenshot_disable_ui_name", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "screenshot_disable", "", 2, false, null)});
        this.f385094d = iAppendAttrs;
        super.set__serialName("acc_strike_newxml");
        super.set__xmlPrefixTag("sysmsg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, 0L, 0, 0, 0L, null, 0, null, null, "", 0});
    }

    public int k() {
        return super.getInteger(this.f385094d + 3);
    }

    public int m() {
        return super.getInteger(this.f385094d + 2);
    }

    public String o() {
        return super.getString(this.f385094d + 5);
    }

    public String p() {
        return super.getString(this.f385094d + 8);
    }

    public long r() {
        return super.getLong(this.f385094d + 4);
    }

    public int s() {
        return super.getInteger(this.f385094d + 6);
    }

    public int t() {
        return super.getInteger(this.f385094d + 0);
    }

    public String u() {
        return super.getString(this.f385094d + 7);
    }

    public int w() {
        return super.getInteger(this.f385094d + 10);
    }

    public String x() {
        return super.getString(this.f385094d + 9);
    }

    public long y() {
        return super.getLong(this.f385094d + 1);
    }
}
