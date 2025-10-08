package com.tencent.mm.plugin.expansions;

import android.content.Context;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xwebutil.y0;
import java.util.ArrayList;
import java.util.Iterator;
import org.xwalk.core.XWalkEnvironment;
import rg0.j1;

@cv4.b
/* loaded from: classes8.dex */
public final class PluginExpansions extends bv4.w implements fw1.e {
    private static final String MMKV_PATH = "EXPANSION_DOWNLOAD_STATUS";
    private static final String TAG = "MicroMsg.exp.PluginExpansions";

    private void execute() {
        ArrayList arrayList = y.f94233a;
        j1.i().c(new x());
        ArrayList arrayList2 = (ArrayList) y.f94234b;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (pair.second instanceof String) {
                m2.j((String) pair.first, "pending log: " + pair.second, null);
            }
            Object obj = pair.second;
            if (obj instanceof Throwable) {
                m2.n((String) pair.first, (Throwable) obj, "pending exception", new Object[0]);
            }
        }
        arrayList2.clear();
        if (a3.q()) {
            if (i0.d()) {
                m2.j(TAG, "request Sync at MAIN process", null);
                i0.f(false);
                return;
            } else {
                m2.j(TAG, "request Async at MAIN process.", null);
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                i0.e(false);
                return;
            }
        }
        if (!a3.s()) {
            if (i0.d()) {
                m2.j(TAG, "request Sync at SUB process", null);
                i0.f(false);
            } else {
                m2.j(TAG, "request Async at SUB process", null);
                i0.e(false);
            }
        }
        m2.j(TAG, "execute done", null);
    }

    private void installed() {
        byte[] bArr = i0.f94206a;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        e0 e0Var = new e0();
        synchronized (y0.class) {
            m2.j("MicroMsg.XWebWithExpansion", "setExpansionImp:%s", e0Var);
            synchronized (y0.class) {
                eg5.k kVar = XWalkEnvironment.f321767a;
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        installed();
        execute();
    }
}
