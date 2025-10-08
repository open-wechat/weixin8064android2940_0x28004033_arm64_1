package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q2 f149686d = new q2();

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap = r2.f149692a;
        Enumeration enumerationKeys = concurrentHashMap.keys();
        kotlin.jvm.internal.o.d(enumerationKeys);
        while (enumerationKeys.hasMoreElements()) {
            Bitmap bitmap = (Bitmap) concurrentHashMap.get((String) enumerationKeys.nextElement());
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        concurrentHashMap.clear();
    }
}
