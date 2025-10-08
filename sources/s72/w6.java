package s72;

import android.os.SystemClock;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f353454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x6 f353455e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f353456f;

    public w6(int i16, x6 x6Var, int i17) {
        this.f353454d = i16;
        this.f353455e = x6Var;
        this.f353456f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        StringBuilder sb6 = new StringBuilder("update Req Interval for ");
        int i16 = this.f353454d;
        sb6.append(i16);
        sb6.append(' ');
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", sb6.toString(), null);
        x6 x6Var = this.f353455e;
        Iterator it = x6Var.f353480a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((f6) next).f352954d == i16) {
                    break;
                }
            }
        }
        f6 f6Var = (f6) next;
        int i17 = this.f353456f;
        if (f6Var != null) {
            f6Var.f352957g = i17;
        }
        Iterator it5 = x6Var.f353480a.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (((f6) next2).f352954d == i16) {
                obj = next2;
                break;
            }
        }
        f6 f6Var2 = (f6) obj;
        if (f6Var2 != null) {
            f6Var2.f352958h = SystemClock.uptimeMillis() + (i17 * 1000);
        }
        f6 f6Var3 = (f6) x6Var.f353481b.get(Integer.valueOf(i16));
        if (f6Var3 != null) {
            f6Var3.f352957g = i17;
        }
        f6 f6Var4 = (f6) x6Var.f353481b.get(Integer.valueOf(i16));
        if (f6Var4 != null) {
            f6Var4.f352958h = SystemClock.uptimeMillis() + (i17 * 1000);
        }
        x6.b(x6Var);
    }
}
