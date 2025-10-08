package me3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerTracker;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lf3.h;

/* loaded from: classes11.dex */
public final /* synthetic */ class c$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, TPThumbPlayerTracker> entry : TPThumbPlayerTracker.getTrackingMap().entrySet()) {
            TPThumbPlayerTracker value = entry.getValue();
            String str = TextUtils.isEmpty(value.stack) ? value.scene : value.stack;
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(str, arrayList);
            }
            arrayList.add(entry.getKey());
        }
        for (Map.Entry entry2 : map.entrySet()) {
            m2.j(c.f304454r, "TP count of stack: %s, id: %s, stack: %s", Integer.valueOf(((List) entry2.getValue()).size()), entry2.getValue(), entry2.getKey());
        }
        if (map.isEmpty()) {
            return;
        }
        ((r4) ((h) n0.c(h.class))).aa();
    }
}
