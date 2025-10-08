package ub0;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;
import tb0.d1;

/* loaded from: classes9.dex */
public final class n implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f371784d;

    public n(q qVar) {
        this.f371784d = qVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onObserveRedDotPathDB, changed: " + aVar.f99561e, null);
        ft4.f fVarDa = this.f371784d.f372752d.da();
        if (fVarDa != null) {
            fVarDa.v(new d1(aVar));
        }
    }
}
