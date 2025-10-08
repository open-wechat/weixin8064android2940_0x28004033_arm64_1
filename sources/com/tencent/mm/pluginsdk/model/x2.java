package com.tencent.mm.pluginsdk.model;

import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* loaded from: classes11.dex */
public abstract class x2 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f179178a = false;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f179179b = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    public abstract Object a(Object... objArr);

    public abstract ExecutorService b();

    public abstract void c(Object obj);

    public void d(Object... objArr) {
    }

    public void e(Object... objArr) {
    }

    public boolean f(Object... objArr) {
        if (this.f179178a) {
            nh5.a.g("MicroMsg.MMAsyncTask Should construct a new Task", false);
        }
        this.f179178a = true;
        d(objArr);
        ExecutorService executorServiceB = b();
        if (executorServiceB == null) {
            return false;
        }
        executorServiceB.execute(new v2(this, objArr));
        return true;
    }
}
