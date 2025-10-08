package y62;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;

/* loaded from: classes.dex */
public final class ga implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ta f430720d;

    /* renamed from: e */
    public final /* synthetic */ String f430721e;

    public ga(ta taVar, String str) {
        this.f430720d = taVar;
        this.f430721e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ta taVar = this.f430720d;
        Context contextB3 = taVar.B3();
        d05.z zVar = d05.z.f207384a;
        if (!(contextB3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.live.viewmodel.d4) zVar.a((AppCompatActivity) contextB3).a(com.tencent.mm.plugin.finder.live.viewmodel.d4.class)).K3(true);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_TASK_BANNER_ANIM_SHOWN_BOOLEAN_SYNC, Boolean.TRUE);
        taVar.f431774q = true;
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewP3 = taVar.P3();
        if (finderLiveTaskBannerViewNewP3 != null) {
            finderLiveTaskBannerViewNewP3.c(this.f430721e, new fa(taVar));
        }
    }
}
