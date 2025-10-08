package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes7.dex */
public class y5 extends gp3.j {

    /* renamed from: d */
    public final int f163289d;

    public y5() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "is_sys_teen_mode_open", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "is_close_with_sys", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "is_sys_age_change", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "is_only_sys_age_change", "", 7, false, null)});
        this.f163289d = iAppendAttrs;
        super.set__serialName("teenmode_intro_data");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Boolean bool = Boolean.FALSE;
        super.replaceDefault(iAppendAttrs, new Object[]{bool, Boolean.TRUE, bool, bool});
    }

    public boolean k() {
        return super.getBoolean(this.f163289d + 1);
    }

    public boolean m() {
        return super.getBoolean(this.f163289d + 3);
    }

    public boolean o() {
        return super.getBoolean(this.f163289d + 2);
    }

    public boolean p() {
        return super.getBoolean(this.f163289d + 0);
    }

    public void r(boolean z16) {
        super.set(this.f163289d + 1, Boolean.valueOf(z16));
    }

    public void s(boolean z16) {
        super.set(this.f163289d + 3, Boolean.valueOf(z16));
    }

    public void t(boolean z16) {
        super.set(this.f163289d + 2, Boolean.valueOf(z16));
    }

    public void u(boolean z16) {
        super.set(this.f163289d + 0, Boolean.valueOf(z16));
    }
}
