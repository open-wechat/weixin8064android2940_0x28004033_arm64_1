package e32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.w5;

/* loaded from: classes2.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f218185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f218186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f218187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(l0 l0Var, c cVar, n1 n1Var) {
        super(0);
        this.f218185d = l0Var;
        this.f218186e = cVar;
        this.f218187f = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = y.f218296a;
        l0 l0Var = this.f218185d;
        Context context = l0Var.f218205d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c cVar = this.f218186e;
        long j16 = 1000;
        yVar.c(context, cVar.f218146a, l0Var.d(), (int) (l0Var.f218208g / j16), true);
        View view = l0Var.f218205d;
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        yVar.d(view, context2, cVar.f218146a, l0Var.d().getItemId(), (int) (l0Var.f218208g / j16), true);
        Context context3 = view.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderBulletUIC finderBulletUIC = (FinderBulletUIC) zVar.a((AppCompatActivity) context3).e(FinderBulletUIC.class);
        if (finderBulletUIC != null) {
            f32.b bVar = (f32.b) this.f218187f;
            int i16 = bVar.f225768o;
            String str = bVar.f225767n;
            w5 w5Var = FinderBulletUIC.B;
            finderBulletUIC.R3(true, i16, str, false);
        }
        return oh5.f0.f319900a;
    }
}
