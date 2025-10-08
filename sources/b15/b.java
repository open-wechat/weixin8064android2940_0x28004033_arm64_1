package b15;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class b extends k2 {

    /* renamed from: d */
    public final /* synthetic */ h f11106d;

    public b(h hVar) {
        this.f11106d = hVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("FinderLiveEntryPreferenceMgr", "onAppBackground activity=" + str, null);
        this.f11106d.f11116f = false;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m2.j("FinderLiveEntryPreferenceMgr", "onAppForeground activity=" + str, null);
        this.f11106d.f11116f = true;
    }
}
