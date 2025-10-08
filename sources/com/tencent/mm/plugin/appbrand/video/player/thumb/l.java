package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import ph5.c1;
import wk5.i0;
import wk5.n0;

/* loaded from: classes13.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f85641a = c1.j(new oh5.l("User-Agent", "user_agent"), new oh5.l("Cookie", "cookies"), new oh5.l("Referer", "referer"));

    public static final String a() {
        int i16;
        String str = com.tencent.mm.app.z.f51272c;
        if (!(str == null || str.length() == 0)) {
            kotlin.jvm.internal.o.d(str);
            int iH = n0.H(str, ':', 0, false, 6, null);
            if (iH >= 0 && (i16 = iH + 1) <= str.length()) {
                String strSubstring = str.substring(i16);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return FlattProperty.PROC_MM;
    }

    public static final int b(ITPPlayer iTPPlayer) {
        kotlin.jvm.internal.o.g(iTPPlayer, "<this>");
        long durationMs = iTPPlayer.getDurationMs();
        if (0 < durationMs) {
            return (int) ((iTPPlayer.getPlayableDurationMs() * 100) / durationMs);
        }
        return 0;
    }

    public static final void c(ITPPlayer iTPPlayer, String url, Map headers) {
        Object next;
        kotlin.jvm.internal.o.g(iTPPlayer, "<this>");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(headers, "headers");
        headers.toString();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : headers.entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = f85641a.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (i0.n(str, (String) ((Map.Entry) next).getKey(), true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Map.Entry entry2 = (Map.Entry) next;
            if (entry2 != null) {
                if (((String) linkedHashMap.put(entry2.getValue(), entry.getValue())) == null) {
                }
            }
        }
        linkedHashMap.toString();
        iTPPlayer.setDataSource(url, linkedHashMap);
    }
}
