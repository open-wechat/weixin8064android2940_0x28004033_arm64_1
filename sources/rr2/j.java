package rr2;

import android.graphics.Point;
import android.view.View;
import vd4.p1;
import wt.h0;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f348742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f348743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f348744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f348745g;

    public j(m mVar, boolean z16, View view, di5.l lVar) {
        this.f348742d = mVar;
        this.f348743e = z16;
        this.f348744f = view;
        this.f348745g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f348742d;
        mVar.U(true);
        boolean z16 = this.f348743e;
        di5.l lVar = this.f348745g;
        if (!z16) {
            lVar.invoke(Boolean.TRUE);
            return;
        }
        p1 p1Var = mVar.f166323f;
        if (p1Var != null) {
            p1Var.i(true);
        }
        h0 h0Var = mVar.D1;
        if (h0Var != null) {
            ((xh1.k) h0Var).e(null, this.f348744f, new Point(1, 1), null, new i(mVar, lVar));
        }
    }
}
