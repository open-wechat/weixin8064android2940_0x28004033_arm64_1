package b15;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class e implements k0 {

    /* renamed from: d */
    public final /* synthetic */ h f11109d;

    public e(h hVar) {
        this.f11109d = hVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) obj;
        h hVar = this.f11109d;
        try {
            boolean zD = hVar.d();
            m2.j("FinderLiveEntryPreferenceMgr", "rcv redDot. enableLiveEntry=" + zD + " inForeground=" + hVar.f11116f, null);
            if (zD && hVar.f11116f) {
                hVar.c(aVar);
            }
        } catch (Exception e16) {
            m2.e("FinderLiveEntryPreferenceMgr", "handle rcv redDot fail, " + e16, null);
        }
    }
}
