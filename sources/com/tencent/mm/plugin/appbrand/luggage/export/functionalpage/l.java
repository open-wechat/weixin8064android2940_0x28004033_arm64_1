package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f80757d;

    public l(m mVar) {
        this.f80757d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f80757d;
        ((n) mVar.F()).H.l(false, rd1.h0.PageConfig);
        ((n) mVar.F()).H.setNavHidden(false);
        ((n) mVar.F()).H.setMainTitle(mVar.I().getResources().getString(R.string.a0n));
        rd1.b bVar = ((n) mVar.F()).H;
        Context contextI = mVar.I();
        Object obj = u3.j.f369215a;
        bVar.setBackgroundColor(u3.f.a(contextI, R.color.a07));
        rd1.b bVar2 = ((n) mVar.F()).H;
        boolean zC = oj.C();
        rd1.j0 j0Var = rd1.j0.WHITE;
        rd1.j0 j0Var2 = rd1.j0.BLACK;
        bVar2.setForegroundStyle((zC ? j0Var : j0Var2).name());
        n nVar = (n) mVar.F();
        if (!oj.C()) {
            j0Var = j0Var2;
        }
        nVar.M1(j0Var.name());
        ((n) mVar.F()).F.setBackgroundColor(u3.f.a(mVar.I(), R.color.a08));
        ((n) mVar.F()).K0(false);
        ((n) mVar.F()).v1("onLoadURL");
    }
}
