package fe2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;

/* loaded from: classes3.dex */
public final class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228124d;

    public j4(l5 l5Var) {
        this.f228124d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        td2.c cVar;
        l5 l5Var = this.f228124d;
        AppCompatActivity activity = l5Var.f389182b;
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((bd2.v) d05.z.f207384a.a(activity).a(bd2.v.class)).f14521e) {
            td2.c cVar2 = l5Var.f389183c;
            if (cVar2 instanceof FinderLiveVisitorPluginLayout) {
                FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = cVar2 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) cVar2 : null;
                if (finderLiveVisitorPluginLayout != null) {
                    finderLiveVisitorPluginLayout.clearForSideBar();
                    return;
                }
                return;
            }
        }
        if (!((zd2.v0) l5Var.c(zd2.v0.class)).D1 || (cVar = l5Var.f389183c) == null) {
            return;
        }
        cVar.onScreenClear(((zd2.v0) l5Var.c(zd2.v0.class)).D1);
    }
}
