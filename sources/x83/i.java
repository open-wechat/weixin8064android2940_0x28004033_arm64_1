package x83;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f421495d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f421496e;

    /* renamed from: f */
    public final /* synthetic */ Interpolator f421497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, ViewGroup viewGroup, Interpolator interpolator) {
        super(0);
        this.f421495d = oVar;
        this.f421496e = viewGroup;
        this.f421497f = interpolator;
    }

    @Override // di5.a
    public Object invoke() {
        Resources resources;
        DisplayMetrics displayMetrics;
        o oVar = this.f421495d;
        f fVar = new f(oVar);
        Interpolator interpolator = this.f421497f;
        kotlin.jvm.internal.o.f(interpolator, "$interpolator");
        ViewGroup forParent = this.f421496e;
        kotlin.jvm.internal.o.g(forParent, "forParent");
        Context context = forParent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        w83.d dVar = new w83.d(context, forParent, fVar, interpolator, null);
        oVar.f421522c = dVar;
        dVar.f389829p = 1;
        Activity activity = oVar.c().getActivity();
        float fG = (activity == null || (resources = activity.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? is4.a.g(oVar.c().getActivity()) : displayMetrics.density;
        float f16 = 100 * fG;
        float f17 = 300 * fG;
        w83.d dVar2 = oVar.f421522c;
        if (dVar2 != null) {
            dVar2.f389827n = f16;
        }
        if (dVar2 != null) {
            dVar2.f389826m = f17;
        }
        return f0.f319900a;
    }
}
