package q21;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f332534d;

    public c(d dVar) {
        this.f332534d = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("DirectGame.AppBrandServiceDirectGameComponentView", "destroy view containers", null);
        d dVar = this.f332534d;
        ba baVar = dVar.f332536r;
        if (baVar != null) {
            baVar.h();
        }
        dVar.f332536r = null;
        ViewGroup viewGroup = dVar.f332537s;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        dVar.f332537s = null;
    }
}
