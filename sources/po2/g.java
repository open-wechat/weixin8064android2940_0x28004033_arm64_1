package po2;

import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f329201d;

    public g(h hVar) {
        this.f329201d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("Finder.FinderTabUIC", "adjust align", null);
        h hVar = this.f329201d;
        FinderTabLayout finderTabLayout = hVar.f329202v;
        if (finderTabLayout != null) {
            finderTabLayout.setVisibility(0);
        }
        b0 b0Var = hVar.f125653n;
        if (b0Var != null) {
            b0Var.a(hVar.f329202v);
        }
    }
}
