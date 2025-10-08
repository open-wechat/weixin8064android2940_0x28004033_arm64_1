package xq0;

import java.util.TimerTask;

/* loaded from: classes6.dex */
public final class h3 extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public int f426396d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f426397e;

    public h3(j3 j3Var) {
        this.f426397e = j3Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        j3 j3Var = this.f426397e;
        int i16 = (int) (jCurrentTimeMillis - j3Var.f426448g);
        if (i16 - this.f426396d >= 500) {
            j3Var.c(i16);
            this.f426396d = i16;
        }
    }
}
