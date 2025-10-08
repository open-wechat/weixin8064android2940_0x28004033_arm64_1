package o65;

import android.view.Surface;
import com.tencent.mm.xeffect.VLogDirector;
import com.tencent.tav.decoder.RenderContext;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f316949d;

    public r(w wVar) {
        this.f316949d = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f316949d;
        String strC = wVar.c();
        StringBuilder sb6 = new StringBuilder("createEGLEnvironment, size:[");
        sb6.append(wVar.f316958c);
        sb6.append(", ");
        sb6.append(wVar.f316959d);
        sb6.append("], surface:");
        Surface surface = wVar.f316962g;
        sb6.append(surface != null ? surface.hashCode() : 0);
        r65.b.c(strC, sb6.toString(), new Object[0]);
        Surface surface2 = wVar.f316962g;
        if (surface2 != null) {
            wVar.f316961f = new RenderContext(wVar.f316958c, wVar.f316959d, surface2);
        } else {
            wVar.f316961f = new RenderContext(wVar.f316958c, wVar.f316959d, null);
        }
        w wVar2 = this.f316949d;
        VLogDirector vLogDirector = wVar2.f316956a;
        vLogDirector.c();
        vLogDirector.e(wVar2.f316957b);
        this.f316949d.f316963h = new y();
        this.f316949d.f316965j = true;
        x xVar = this.f316949d.f316973r;
        xVar.getClass();
        xVar.f316979d = System.currentTimeMillis() - xVar.f316978c;
        w wVar3 = this.f316949d;
        synchronized (wVar3.f316969n) {
            Iterator it = wVar3.f316969n.iterator();
            while (it.hasNext()) {
                ((di5.a) it.next()).invoke();
            }
            wVar3.f316969n.clear();
        }
        r65.b.c(this.f316949d.c(), "initEGL finished", new Object[0]);
    }
}
