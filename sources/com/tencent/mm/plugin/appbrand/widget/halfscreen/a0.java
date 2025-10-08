package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.content.res.Resources;
import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;

/* loaded from: classes8.dex */
public final class a0 extends cb1.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseAppBrandSingleCloseCapsuleBar f85896a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f85897b;

    public a0(BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBar, j0 j0Var) {
        this.f85896a = baseAppBrandSingleCloseCapsuleBar;
        this.f85897b = j0Var;
    }

    @Override // cb1.i0
    public void a(float f16) throws Resources.NotFoundException {
        BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBar = this.f85896a;
        int color = baseAppBrandSingleCloseCapsuleBar.getContext().getResources().getColor(baseAppBrandSingleCloseCapsuleBar.h(R.color.aaw));
        cb1.v vVar = this.f85897b.f85925a.f70493y;
        int iArgb = Color.argb((int) (f16 * 255), Color.red(color), Color.green(color), Color.blue(color));
        if (vVar.f21684b != null) {
            vVar.c().setBackgroundColor(iArgb);
        }
    }
}
