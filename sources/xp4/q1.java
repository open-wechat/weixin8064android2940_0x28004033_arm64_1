package xp4;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class q1 implements zw.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f426089a;

    public q1(t1 t1Var) {
        this.f426089a = t1Var;
    }

    @Override // zw.i
    public boolean a(ViewGroup viewGroup, View view, int i16) {
        t1 t1Var = this.f426089a;
        u1 u1Var = t1Var.f426119f;
        if (u1Var.f426149w && u1Var.g(i16)) {
            t1Var.f426119f.a(i16);
        }
        return true;
    }
}
