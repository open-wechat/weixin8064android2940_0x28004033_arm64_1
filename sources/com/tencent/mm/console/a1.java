package com.tencent.mm.console;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class a1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        final long longExtra = intent.getLongExtra("cmd", 0L);
        String[] stringArrayExtra = intent.getStringArrayExtra("args");
        final ArrayList arrayList = new ArrayList();
        if (stringArrayExtra != null) {
            Collections.addAll(arrayList, stringArrayExtra);
        } else {
            arrayList.add("nothing");
        }
        ((rd5.t0) rd5.t0.f344539d).b(new Runnable() { // from class: com.tencent.mm.console.a1$$a
            @Override // java.lang.Runnable
            public final void run() {
                com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
                ArrayList args = arrayList;
                kotlin.jvm.internal.o.g(args, "args");
                com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().d(longExtra, args);
            }
        }, "TEST_ROAM_DO_DEBUG_CMD");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "Roam data compare: %s, %s", Long.valueOf(longExtra), arrayList);
    }
}
