package o34;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import nk0.x;

/* loaded from: classes3.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f316345d = new h();

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map;
        p pVar = m.f316350b;
        if (pVar != null && (map = pVar.f327891n) != null) {
            for (Map.Entry entry : map.entrySet()) {
                MagicSclViewContainer magicSclViewContainer = ((x) entry.getValue()).f312505l;
                if (magicSclViewContainer != null) {
                    magicSclViewContainer.removeAllViews();
                }
                String str = ((x) entry.getValue()).f312495b;
            }
        }
        p pVar2 = m.f316350b;
        if (pVar2 != null) {
            pVar2.I();
        }
        m.f316350b = null;
        m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "forceCleanUp reset MagicLiveCardMgr", null);
    }
}
