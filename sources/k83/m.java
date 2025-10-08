package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f287500d;

    public m(n nVar) {
        this.f287500d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f287500d;
        nVar.f287517d.f141501f.setTag(Boolean.TRUE);
        nVar.f287517d.f141511s.setTag(Boolean.FALSE);
        CollapseView collapseView = nVar.f287517d;
        collapseView.a(collapseView.f141504i);
        nVar.f287517d.f141502g.setAlpha(0.0f);
        nVar.f287517d.f141502g.animate().alpha(1.0f).setDuration(nVar.f287517d.f141500e).start();
        nVar.f287517d.f();
        if (nVar.f287517d.f141510r == null || com.tencent.mm.plugin.multitalk.model.e3.sa().f141374v) {
            return;
        }
        com.tencent.mm.plugin.multitalk.model.u0.g(1, nVar.f287517d.f141510r, 2);
        com.tencent.mm.plugin.multitalk.model.e3.sa().f141374v = true;
    }
}
