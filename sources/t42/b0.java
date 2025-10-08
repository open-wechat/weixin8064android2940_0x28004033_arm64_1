package t42;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import pp2.k9;

/* loaded from: classes2.dex */
public final class b0 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f360786g;

    /* renamed from: h */
    public final /* synthetic */ f1 f360787h;

    /* renamed from: i */
    public final /* synthetic */ View f360788i;

    /* renamed from: m */
    public final /* synthetic */ y42.l0 f360789m;

    public b0(c75.s0 s0Var, f1 f1Var, View view, y42.l0 l0Var) {
        this.f360786g = s0Var;
        this.f360787h = f1Var;
        this.f360788i = view;
        this.f360789m = l0Var;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if ((ev5 instanceof g42.f) && ((g42.f) ev5).f236016d == 19) {
            c75.s0 s0Var = this.f360786g;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Object objA = zVar.a((AppCompatActivity) context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            h42.c cVarO0 = k9.O0((k9) objA, 0, 1, null);
            if (cVarO0 != null) {
                cVarO0.d(this);
            }
            this.f360787h.R(s0Var, this.f360788i, this.f360789m);
        }
    }
}
