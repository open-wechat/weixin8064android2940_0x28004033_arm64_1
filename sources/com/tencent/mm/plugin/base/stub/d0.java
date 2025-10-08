package com.tencent.mm.plugin.base.stub;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class d0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        synchronized (e0.class) {
            m2.j("MicroMsg.WXBizLogic", "Safe Launch WXBizEntry checkStartWXBizEntry intent:%s", e0.f88313b);
            Intent intent = e0.f88313b;
            if (intent == null) {
                return;
            }
            long longExtra = intent.getLongExtra("__BIZ_ENTRY_ENTER_ID", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - longExtra;
            if (!e0.l(e0.f88313b) && Math.abs(jCurrentTimeMillis) < 5000) {
                m2.j("MicroMsg.WXBizLogic", "Safe Launch WXBizEntry checkStartWXBizEntry startActivity costTime %d for enterId:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(longExtra));
                e0.f88313b.putExtra("__BIZ_ENTRY_FROM_RETRY", true);
                Context context = a3.f181960a;
                Intent intent2 = e0.f88313b;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/WXBizLogic", "doCheckStartWXBizEntry", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/base/stub/WXBizLogic", "doCheckStartWXBizEntry", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                synchronized (e0.class) {
                    e0.f88313b = null;
                    e0.p(30);
                }
            }
        }
    }
}
