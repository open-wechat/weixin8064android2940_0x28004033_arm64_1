package bb0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import oh5.f0;
import pa4.e0;

/* loaded from: classes6.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final s f13985d = new s();

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var;
        e0 e0Var = e0.f326186d;
        boolean z16 = r4.H("MMKV_NAME_XUPDATE_COMM_KV").getBoolean("MMKV_KEY_NeedNotifyFlag", false);
        m2.j("MicroMsg.XUpdate.XUpdateManager", "tryNotifyUpdateWithRedDotAndDialog " + z16, null);
        if (z16) {
            String string = r4.H("MMKV_NAME_XUPDATE_COMM_KV").getString("MMKV_KEY_LastNotifyMd5", "");
            m2.j("MicroMsg.XUpdate.XUpdateManager", "notifyChangeIfNeed " + string + ' ' + e0Var.b().f396247g, null);
            if (!kotlin.jvm.internal.o.b(string, e0Var.b().f396247g)) {
                r4.H("MMKV_NAME_XUPDATE_COMM_KV").putString("MMKV_KEY_LastNotifyMd5", e0Var.b().f396247g);
                Iterator it = ((ArrayList) e0.f326194o).iterator();
                while (it.hasNext()) {
                    di5.l lVar = (di5.l) ((WeakReference) it.next()).get();
                    if (lVar != null) {
                        lVar.invoke(e0Var.b());
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        it.remove();
                    }
                }
            }
            e0Var.n(false, "notify success");
        }
    }
}
