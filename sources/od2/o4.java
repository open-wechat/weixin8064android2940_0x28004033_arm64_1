package od2;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f318438d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g4 f318439e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z52.h f318440f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(s4 s4Var, g4 g4Var, z52.h hVar) {
        super(0);
        this.f318438d = s4Var;
        this.f318439e = g4Var;
        this.f318440f = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        i82.h hVar = this.f318438d.f318539h;
        if (hVar != null) {
            View view = this.f318439e.f318265d;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            hVar.f((ViewGroup) view, this.f318440f);
        }
        return oh5.f0.f319900a;
    }
}
