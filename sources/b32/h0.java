package b32;

import android.app.Activity;
import android.content.res.Resources;
import dz0.qa;
import java.lang.ref.WeakReference;
import nt0.kc;
import wq4.jt1;

/* loaded from: classes.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f11558d = new h0();

    public h0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Activity activity;
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        if (activity != null) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            jt1 jt1Var = new jt1();
            jt1Var.set(4, Long.valueOf(kc.a()));
            jt1Var.set(3, 9);
            ((f12.a1) qaVar).sb(activity, jt1Var);
        }
        return oh5.f0.f319900a;
    }
}
