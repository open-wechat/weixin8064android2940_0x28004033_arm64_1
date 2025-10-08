package cq1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f205264d;

    public b() {
        this.f205264d = 0L;
        this.f205264d = System.currentTimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.BadBinder", hashCode() + "#send_bad#", null);
    }
}
