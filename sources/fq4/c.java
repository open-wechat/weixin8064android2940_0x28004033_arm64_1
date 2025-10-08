package fq4;

import android.content.Context;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import p53.t0;
import v55.w;
import yw0.r;
import yw0.t;
import zw0.n;

/* loaded from: classes7.dex */
public final class c extends j {
    @Override // fq4.j
    public void n(FrameLayout containerView, g73.d dVar, int i16, int i17) {
        MvvmView mvvmView;
        o.g(containerView, "containerView");
        if (dVar == null || (mvvmView = (MvvmView) containerView.findViewById(R.id.tsl)) == null) {
            return;
        }
        on4.a aVar = new on4.a();
        aVar.fromXml(dVar.getString(dVar.f236587d + 13));
        ju0.l lVar = new ju0.l();
        String strNa = ((y40.b) ((t0) n0.c(t0.class))).Na(dVar, w.f378985m, dVar.k(), "", "", true, false);
        if (!w6.k(strNa)) {
            strNa = ((y40.b) ((t0) n0.c(t0.class))).Na(dVar, w.f378984i, dVar.k(), "", "", true, false);
        }
        lVar.y(strNa);
        lVar.C(aVar.u());
        lVar.B(aVar.r());
        lVar.f284229d = lk.a(containerView.getContext(), 4);
        mvvmView.setViewModel(lVar);
    }

    @Override // fq4.j
    public void o(FrameLayout containerView, int i16) {
        o.g(containerView, "containerView");
        n nVarAa = ((t) ((r) n0.c(r.class))).aa();
        Context context = containerView.getContext();
        o.f(context, "getContext(...)");
        MvvmView mvvmViewL = ((xz4.a) nVarAa).l(context);
        mvvmViewL.setId(R.id.tsl);
        containerView.addView(mvvmViewL, -2, -2);
    }
}
