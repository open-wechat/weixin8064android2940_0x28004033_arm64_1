package u32;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.xa;

/* loaded from: classes2.dex */
public final class u extends s65.n0 {

    /* renamed from: a */
    public sf2.y0 f369496a;

    /* renamed from: b */
    public final /* synthetic */ c75.s0 f369497b;

    /* renamed from: c */
    public final /* synthetic */ v f369498c;

    public u(c75.s0 s0Var, v vVar) {
        this.f369497b = s0Var;
        this.f369498c = vVar;
    }

    @Override // s65.n0
    public boolean getAdditionalCondition(View target) {
        kotlin.jvm.internal.o.g(target, "target");
        Context context = target.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        xa xaVar = (xa) zVar.a((AppCompatActivity) context).e(xa.class);
        int iB3 = xaVar != null ? xaVar.B3() : -1;
        Context context2 = this.f369497b.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar2.a((AppCompatActivity) context2).a(fk2.r.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (iB3 == -1 || iB3 == 1) && ((fk2.r) c1VarA).f230575f;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return ((sf2.y0) this.f369497b.f20435i).getItemId();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        sf2.y0 y0Var;
        kotlin.jvm.internal.o.g(view, "view");
        c75.s0 s0Var = this.f369497b;
        sf2.y0 y0Var2 = (sf2.y0) s0Var.f20435i;
        if (!y0Var2.f355659d.f1()) {
            if (!z16 || (y0Var = this.f369496a) == null) {
                return;
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(fk2.r.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((fk2.r) c1VarA).I3(context2, y0Var, y0Var2.f355663h);
            this.f369496a = null;
            return;
        }
        if (!z16) {
            this.f369496a = null;
            Context context3 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context3).a(fk2.r.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            Context context4 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context4, "getContext(...)");
            ((fk2.r) c1VarA2).I3(context4, y0Var2, y0Var2.f355663h);
            return;
        }
        this.f369496a = y0Var2;
        this.f369498c.getClass();
        Rect rect = new Rect();
        s0Var.itemView.getLocalVisibleRect(rect);
        y0Var2.f355663h = rect.height() > s0Var.l().computeVerticalScrollOffset();
        Context context5 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        d05.z zVar3 = d05.z.f207384a;
        if (!(context5 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA3 = zVar3.a((AppCompatActivity) context5).a(fk2.r.class);
        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
        Context context6 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        ((fk2.r) c1VarA3).F3(context6, y0Var2, y0Var2.f355663h);
    }
}
