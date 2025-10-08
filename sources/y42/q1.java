package y42;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderWeAppHalfScreenScListener;
import com.tencent.mm.plugin.finder.viewmodel.component.f4;
import t42.j7;

/* loaded from: classes8.dex */
public final class q1 implements np.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f429675a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f429676b;

    public q1(c75.s0 s0Var, l0 l0Var) {
        this.f429675a = s0Var;
        this.f429676b = l0Var;
    }

    @Override // np.b
    public void a(Object appBundle) {
        c75.s0 s0Var;
        kotlin.jvm.internal.o.g(appBundle, "appBundle");
        if (appBundle instanceof j11.w0) {
            j11.w0 w0Var = (j11.w0) appBundle;
            if (kotlin.jvm.internal.o.b(w0Var.G, HalfScreenConfig.Y) || (s0Var = this.f429675a) == null) {
                return;
            }
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            f4 f4Var = (f4) zVar.a((AppCompatActivity) context).a(f4.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            Fragment fragment = ((j7) zVar2.a((AppCompatActivity) context2).a(j7.class)).getFragment();
            l0 l0Var = this.f429676b;
            FinderWeAppHalfScreenScListener finderWeAppHalfScreenScListener = new FinderWeAppHalfScreenScListener(true, f4Var.G3(fragment, l0Var.f429616f, s0Var));
            HalfScreenConfig halfScreenConfig = w0Var.G;
            if (halfScreenConfig != null) {
                halfScreenConfig.f72945p = finderWeAppHalfScreenScListener;
            }
            w0Var.K = new p1();
            cp.a.f204708b = true;
            StringBuilder sb6 = new StringBuilder("jumpEcs in Finder, isHalfMiniProgramShowing, feedid is ");
            BaseFinderFeed baseFinderFeed = l0Var.f429616f;
            sb6.append(baseFinderFeed != null ? Long.valueOf(baseFinderFeed.getItemId()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", sb6.toString(), null);
        }
    }
}
