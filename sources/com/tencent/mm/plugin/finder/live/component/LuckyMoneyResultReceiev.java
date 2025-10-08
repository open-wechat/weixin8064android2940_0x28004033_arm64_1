package com.tencent.mm.plugin.finder.live.component;

import aj0.c;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import c65.b;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ma5.g;
import p62.w3;
import p62.z3;
import rb2.f2;
import tb2.e;
import zd2.x0;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/component/LuckyMoneyResultReceiev;", "Landroid/os/ResultReceiver;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LuckyMoneyResultReceiev extends ResultReceiver {

    /* renamed from: d */
    public final String f105700d;

    /* renamed from: e */
    public final WeakReference f105701e;

    /* renamed from: f */
    public WeakReference f105702f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuckyMoneyResultReceiev(z3 presenter, Handler handler) {
        super(handler);
        o.g(presenter, "presenter");
        o.g(handler, "handler");
        this.f105700d = "LuckyMoneyResultReceiev";
        this.f105701e = new WeakReference(presenter);
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        super.onReceiveResult(i16, bundle);
        z3 z3Var = (z3) this.f105701e.get();
        WeakReference weakReference = this.f105702f;
        w3 w3Var = weakReference != null ? (w3) weakReference.get() : null;
        m2.j(this.f105700d, "openLuckyMoney presenter:" + z3Var + ",LuckyMoneyShowInfo:" + w3Var + ", result:" + i16, null);
        if (z3Var == null || w3Var == null) {
            return;
        }
        if (i16 != -1) {
            if (i16 != 1) {
                return;
            }
            z3Var.i(w3Var);
            return;
        }
        c cVar = z3Var.f325257e;
        k0 k0Var = cVar instanceof k0 ? (k0) cVar : null;
        Object context = k0Var != null ? k0Var.getContext() : null;
        e eVar = z3Var.f325256d;
        g gVarJ = new f2(((x0) eVar.a(x0.class)).f444317q.getLong(0), ((x0) eVar.a(x0.class)).f444313m, ((x0) eVar.a(x0.class)).f444321u, ((x0) eVar.a(x0.class)).f444314n, w3Var.f325189a.getString(0)).j();
        if (context != null && (context instanceof MMActivity)) {
            gVarJ.m((b) context);
        }
        z3Var.i(w3Var);
    }
}
