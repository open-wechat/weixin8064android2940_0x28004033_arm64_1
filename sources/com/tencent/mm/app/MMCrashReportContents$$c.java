package com.tencent.mm.app;

import android.util.Pair;
import java.util.List;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$c implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        StringBuilder sb6 = (StringBuilder) obj2;
        String str2 = MMCrashReportContents.f50586a;
        boolean z16 = true;
        List<Pair> list = (List) ((e4) obj).c(true);
        if (list == null) {
            return;
        }
        for (Pair pair : list) {
            if (z16) {
                z16 = false;
            } else {
                sb6.append('\n');
            }
            String str3 = (String) pair.first;
            Integer num = (Integer) pair.second;
            sb6.append("#xwalk.");
            sb6.append(str3);
            sb6.append('=');
            sb6.append(num);
        }
    }
}
