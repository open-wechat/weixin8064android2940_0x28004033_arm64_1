package rq0;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class m1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o1 f348133d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f348134e;

    public m1(o1 o1Var, di5.a aVar) {
        this.f348133d = o1Var;
        this.f348134e = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity context = this.f348133d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        this.f348134e.invoke();
    }
}
