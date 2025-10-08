package com.tencent.mm.console;

import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.Iterator;
import v15.a$$c;

/* loaded from: classes6.dex */
public class p2 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((com.tencent.mm.feature.performance.w1) ((c70.a3) bv4.n0.c(c70.a3.class))).getClass();
        int intExtra = intent.getIntExtra("pid", -1);
        if (intExtra == -1) {
            intExtra = Process.myPid();
        }
        String stringExtra = intent.getStringExtra("tracePath");
        int intExtra2 = intent.getIntExtra("bufferSize", 0);
        int intExtra3 = intent.getIntExtra("intervalUs", 0);
        int intExtra4 = intent.getIntExtra("durationMs", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MatrixShellService", "Gonna sampling trace pid(%s), tracePath(%s), bufferSize(%s), intervalUs(%s), durationMs(%s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2), Integer.valueOf(intExtra3), Integer.valueOf(intExtra4));
        if (intExtra == Process.myPid()) {
            v15.a.a(intExtra, stringExtra, intExtra2, intExtra3, intExtra4);
            return;
        }
        Iterator it = ((ArrayList) zg.c.n(com.tencent.mm.sdk.platformtools.a3.f181960a)).iterator();
        while (it.hasNext()) {
            f4.d dVar = (f4.d) it.next();
            if (((Integer) dVar.f225778a).intValue() == intExtra) {
                String str = (String) dVar.f225779b;
                Bundle bundle = new Bundle();
                if (stringExtra != null) {
                    bundle.putString("tracePath", stringExtra);
                }
                if (intExtra2 > 0) {
                    bundle.putInt("bufferSize", intExtra2);
                }
                if (intExtra3 > 0) {
                    bundle.putInt("intervalUs", intExtra3);
                }
                if (intExtra4 > 0) {
                    bundle.putInt("durationMs", intExtra4);
                }
                com.tencent.mm.ipcinvoker.d0.d(str, bundle, v15.a.class, new a$$c());
                return;
            }
        }
    }
}
