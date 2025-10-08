package t42;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import pp2.k9;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f360815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360817f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f360818g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f1 f1Var, c75.s0 s0Var, View view, y42.l0 l0Var) {
        super(0);
        this.f360815d = f1Var;
        this.f360816e = s0Var;
        this.f360817f = view;
        this.f360818g = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f360817f;
        f1 f1Var = this.f360815d;
        String str = f1Var.f360899v;
        com.tencent.mm.sdk.platformtools.m2.j(str, "showToast", null);
        y42.l0 l0Var = this.f360818g;
        mv0 mv0VarM = f1Var.M(l0Var);
        if (mv0VarM == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "showToast, getCardStyle is null", null);
        } else {
            z7 z7Var = l0Var.f429606J;
            if (z7Var != null) {
                z7Var.f361404a = true;
            }
            c75.s0 s0Var = this.f360816e;
            TextView textView = (TextView) s0Var.n(R.id.swj);
            ViewGroup viewGroup = f1Var.G;
            if (viewGroup != null) {
                f1Var.J(viewGroup, 0);
            }
            textView.setText(mv0VarM.getString(12));
            com.tencent.mm.sdk.platformtools.m2.j(str, "startShowCardCountdown", null);
            kotlinx.coroutines.q2 q2Var = f1Var.A;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            f1Var.A = kotlinx.coroutines.l.d((kotlinx.coroutines.x0) ((oh5.n) f1Var.f360905z).getValue(), null, null, new e1(f1Var, s0Var, view, l0Var, null), 3, null);
            d1 d1Var = new d1(f1Var);
            f1Var.f360893l1 = d1Var;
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
                cVarO0.a(d1Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
