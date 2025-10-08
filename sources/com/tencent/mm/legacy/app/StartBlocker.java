package com.tencent.mm.legacy.app;

import android.app.PendingIntent;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class StartBlocker {
    private static final List<Object> sBlockers = new ArrayList();

    public static PendingIntent shouldBlock(Context context) {
        Iterator<Object> it = sBlockers.iterator();
        while (it.hasNext()) {
            s.e.a(it.next());
            try {
                throw null;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
