package com.tencent.mm.plugin.webview.ui.tools;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class y4 {

    /* renamed from: a, reason: collision with root package name */
    public static final y4 f177481a = new y4();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f177482b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f177483c = new ConcurrentHashMap();

    public final synchronized void a(String str) {
        ArrayList arrayList = (ArrayList) f177483c.get(str);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        f177483c.clear();
    }
}
