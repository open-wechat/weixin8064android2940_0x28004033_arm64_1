package t42;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class o6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f361138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b52.h f361139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361140f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361141g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f361142h;

    public o6(y42.l0 l0Var, b52.h hVar, c75.s0 s0Var, View view, String str) {
        this.f361138d = l0Var;
        this.f361139e = hVar;
        this.f361140f = s0Var;
        this.f361141g = view;
        this.f361142h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y42.l0 l0Var = this.f361138d;
        l0Var.A = false;
        b52.h hVar = this.f361139e;
        if (hVar != null) {
            b52.k.a(hVar, this.f361140f, this.f361141g, l0Var, true, null, 16, null);
        }
        StringBuilder sb6 = new StringBuilder("onJumpViewFocus source=");
        sb6.append(this.f361142h);
        sb6.append(", feedId=");
        BaseFinderFeed baseFinderFeed = this.f361138d.f429616f;
        sb6.append(ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        sb6.append(" onRealShow view.isVisible=");
        sb6.append(this.f361141g.getVisibility() == 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", sb6.toString(), null);
    }
}
