package com.tencent.mm.plugin.finder.assist;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Point;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderWeAppHalfScreenScListener;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public final class r5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f97039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f97040e;

    public r5(Activity activity, di5.a aVar) {
        this.f97039d = activity;
        this.f97040e = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Uri.Builder builderBuildUpon = Uri.parse("pages/index/index.html").buildUpon();
        kotlin.jvm.internal.o.f(builderBuildUpon, "buildUpon(...)");
        builderBuildUpon.appendQueryParameter("showdetail", "true");
        builderBuildUpon.appendQueryParameter("to_auth_company", "true");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(builderBuildUpon.build());
        sb6.append("&username=");
        Activity context = this.f97039d;
        sb6.append(np2.c.e(context));
        String string = sb6.toString();
        j0 j0Var = (j0) bv4.n0.c(j0.class);
        if (string == null) {
            string = "";
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        j11.w0 w0Var = new j11.w0();
        if (((Boolean) ((q32.a) ((oh5.n) a20.f119198r4).getValue()).p()).booleanValue()) {
            w0Var.f275954c = 2;
        }
        w0Var.H = h21.f3.OPAQUE;
        w0Var.f275950a = "gh_4ee148a6ecaa@app";
        w0Var.f275960f = string;
        w0Var.f275967k = 1201;
        HalfScreenConfig.BackgroundShapeConfig backgroundShapeConfig = new HalfScreenConfig.BackgroundShapeConfig(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36490c9), true, true, false, false, 24, null);
        Point pointB = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i18 >= i17) {
                i17 = i18;
            }
            i18 = i17;
        }
        w0Var.G = new HalfScreenConfig(true, (int) (i18 * 0.45d), h21.z1.f258424d, true, backgroundShapeConfig, false, null, h21.a2.f258102f, true, false, new FinderWeAppHalfScreenScListener(true, null), h21.f2.f258170e, false, false, null, true, 0, null, 0, 0, 0, false, false, false, null, false, null, (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36520d1), false, null, false, -1, false, false, false, false, null, null, null, false, null, null, false, 1742696544, 2042, null);
        w0Var.f275965i = new b();
        w0Var.K = new d();
        cp.a.f204708b = true;
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        di5.a aVar = this.f97040e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
