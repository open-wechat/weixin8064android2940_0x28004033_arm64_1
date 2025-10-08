package to;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class w {

    /* renamed from: a */
    public Handler f366104a;

    /* renamed from: b */
    public HandlerThread f366105b;

    /* renamed from: d */
    public final v f366107d;

    /* renamed from: c */
    public final Boolean f366106c = Boolean.FALSE;

    /* renamed from: e */
    public int f366108e = 1;

    public w(j jVar) {
        this.f366107d = new v(jVar, null);
    }

    public final boolean a() {
        if (this.f366108e == 1) {
            return this.f366104a != null;
        }
        HandlerThread handlerThread = this.f366105b;
        return (handlerThread == null || !handlerThread.isAlive() || this.f366104a == null) ? false : true;
    }

    public void b(int i16) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i16;
        if (a()) {
            this.f366104a.sendMessage(messageObtain);
        }
    }

    public void c(int i16) {
        m2.j("DanmakuManager", "checkedThreadAlive mDrawingThreadType:%d", Integer.valueOf(this.f366108e));
        boolean z16 = this.f366108e == 1;
        v vVar = this.f366107d;
        if (z16) {
            if (this.f366104a == null) {
                this.f366104a = new Handler(Looper.getMainLooper(), vVar);
            }
        } else if (this.f366104a == null) {
            if (this.f366105b == null) {
                int i17 = wd5.i.f391268b;
                HandlerThread handlerThreadA = wd5.f.a("DanmakuManager", 5);
                this.f366105b = handlerThreadA;
                handlerThreadA.start();
            }
            m2.j("DanmakuManager", "checkedThreadAlive mDrawThread start ", Boolean.valueOf(this.f366105b.isAlive()));
            this.f366104a = new Handler(this.f366105b.getLooper(), vVar);
        }
    }
}
