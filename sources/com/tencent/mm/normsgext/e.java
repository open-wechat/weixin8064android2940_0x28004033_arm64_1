package com.tencent.mm.normsgext;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f68083d;

    /* renamed from: e */
    public final /* synthetic */ CountDownLatch f68084e;

    public e(String str, CountDownLatch countDownLatch) {
        this.f68083d = str;
        this.f68084e = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f68083d);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/normsgext/d$m$1", "run", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/normsgext/d$m$1", "run", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        this.f68084e.countDown();
    }
}
