package l15;

import android.os.Bundle;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import gp3.j;

/* loaded from: classes9.dex */
public class a extends j {

    /* renamed from: d, reason: collision with root package name */
    public Bundle f295155d;

    /* renamed from: e, reason: collision with root package name */
    public Class f295156e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f295157f;

    /* renamed from: g, reason: collision with root package name */
    public final int f295158g;

    public a() {
        com.tencent.mm.protobuf.j jVarE = com.tencent.mm.protobuf.j.e(0, "activityClassName", "", 1, false, null);
        Boolean bool = Boolean.TRUE;
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "enablePullDownClose", "", 7, false, null), jVarE, com.tencent.mm.protobuf.j.e(0, "navigationBarTransparent", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "isUseTransparentActivity", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "fullScreen", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "smoothAnim", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "requestCode", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "forceOrientation", "", 2, false, null)});
        this.f295158g = iAppendAttrs;
        super.set__serialName("HalfScreenStartParam");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        this.f295156e = MMHalfScreenDialogFragment.class;
        Boolean bool2 = Boolean.FALSE;
        super.replaceDefault(iAppendAttrs, new Object[]{bool, "", bool2, bool, bool2, bool2, -1, -1});
    }

    public void A(boolean z16) {
        super.set(this.f295158g + 2, Boolean.valueOf(z16));
    }

    public void B(int i16) {
        super.set(this.f295158g + 6, Integer.valueOf(i16));
    }

    public void C(boolean z16) {
        super.set(this.f295158g + 5, Boolean.valueOf(z16));
    }

    public void D(boolean z16) {
        super.set(this.f295158g + 3, Boolean.valueOf(z16));
    }

    public String k() {
        return super.getString(this.f295158g + 1);
    }

    public boolean m() {
        return super.getBoolean(this.f295158g + 0);
    }

    public int o() {
        return super.getInteger(this.f295158g + 7);
    }

    public boolean p() {
        return super.getBoolean(this.f295158g + 4);
    }

    public boolean r() {
        return super.getBoolean(this.f295158g + 2);
    }

    public int s() {
        return super.getInteger(this.f295158g + 6);
    }

    public boolean t() {
        return super.getBoolean(this.f295158g + 5);
    }

    public boolean u() {
        return super.getBoolean(this.f295158g + 3);
    }

    public void w(String str) {
        super.set(this.f295158g + 1, str);
    }

    public void x(boolean z16) {
        super.set(this.f295158g + 0, Boolean.valueOf(z16));
    }

    public void y(int i16) {
        super.set(this.f295158g + 7, Integer.valueOf(i16));
    }

    public void z(boolean z16) {
        super.set(this.f295158g + 4, Boolean.valueOf(z16));
    }
}
