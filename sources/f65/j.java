package f65;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes8.dex */
public class j extends d {

    /* renamed from: d */
    public final a f226159d;

    /* renamed from: e */
    public final Looper f226160e;

    /* renamed from: f */
    public final String f226161f;

    public j(a aVar, String str) {
        this.f226160e = aVar.getLooper();
        this.f226159d = aVar;
        this.f226161f = str;
    }

    @Override // f65.d
    public void a(Runnable runnable) {
        this.f226159d.post(runnable);
    }

    @Override // f65.d
    public void b(Runnable runnable, long j16) {
        a aVar = this.f226159d;
        if (j16 >= 0) {
            aVar.postDelayed(runnable, j16);
        } else {
            aVar.post(runnable);
        }
    }

    @Override // f65.d
    public void c() {
        this.f226159d.a();
    }

    @Override // f65.d
    public String d() {
        return this.f226161f;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SingleScheduler{, mLooper=");
        Looper looper = this.f226160e;
        sb6.append(looper);
        sb6.append(", mType='");
        sb6.append(this.f226161f);
        sb6.append("', Thread =");
        sb6.append(looper.getThread());
        sb6.append(", Object=");
        sb6.append(super.toString());
        sb6.append('}');
        return sb6.toString();
    }

    public j(Looper looper, String str) {
        this(new b(new Handler(looper)), str);
    }
}
