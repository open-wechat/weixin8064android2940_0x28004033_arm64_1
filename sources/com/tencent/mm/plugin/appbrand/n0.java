package com.tencent.mm.plugin.appbrand;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final n0 f81054d = new n0();

    public n0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.cp9);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        m0 m0Var = new m0(string, "app_brand_pay_guide.pag", 1, 2, com.tencent.mm.sdk.platformtools.a3.f181964e.getText(R.string.bx_), null, null, true, null);
        String string2 = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.cpo);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return ph5.c0.i(m0Var, new m0(string2, "app_brand_short_play_guide.pag", 0, 1, null, com.tencent.mm.sdk.platformtools.a3.f181964e.getText(R.string.bx_), com.tencent.mm.sdk.platformtools.a3.f181964e.getText(R.string.cma), true, null));
    }
}
