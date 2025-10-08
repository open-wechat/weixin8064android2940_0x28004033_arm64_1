package com.tencent.mm.sdk.platformtools;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class l7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f182321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f182322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f182323f;

    public l7(String str, long j16, boolean z16) {
        this.f182321d = str;
        this.f182322e = j16;
        this.f182323f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onContentChange fileAdded, filePath: ");
        String str = this.f182321d;
        sb6.append(str);
        sb6.append(", screenShotTime: ");
        long j16 = this.f182322e;
        sb6.append(j16);
        sb6.append(", isPending: ");
        boolean z16 = this.f182323f;
        sb6.append(z16);
        m2.j("MicroMsg.ScreenShotUtil", sb6.toString(), null);
        Iterator it = o7.f182410c.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            try {
                i7 i7Var = (i7) weakReference.get();
                if (i7Var != null) {
                    i7Var.t0(str, j16, z16);
                } else {
                    o7.f182410c.remove(weakReference);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.ScreenShotUtil", "onContentChange, " + weakReference + " failed: " + e16.getMessage(), null);
            }
        }
    }
}
