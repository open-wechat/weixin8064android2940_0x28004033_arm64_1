package cp0;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class q2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a7 f204990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204991f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204992g;

    public q2(pq0.a0 a0Var, a7 a7Var, i1 i1Var, pq0.r rVar) {
        this.f204989d = a0Var;
        this.f204990e = a7Var;
        this.f204991f = i1Var;
        this.f204992g = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f204989d.b(1.0d);
        this.f204990e.setSpeed(1.0d);
        i1 i1Var = this.f204991f;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new p2(i1Var, this.f204992g, null), 3, null);
    }
}
