package u81;

import android.view.KeyEvent;
import com.tencent.mm.plugin.appbrand.ec;

/* loaded from: classes8.dex */
public final class q extends ec {

    /* renamed from: c */
    public final /* synthetic */ w f371400c;

    public q(w wVar) {
        this.f371400c = wVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (1 == event.getAction()) {
            return false;
        }
        w wVar = this.f371400c;
        di5.p pVar = wVar.f371430v;
        if (pVar != null) {
        }
        wVar.e();
        return true;
    }
}
