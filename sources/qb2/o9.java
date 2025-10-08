package qb2;

import android.os.SystemClock;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f334744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f334745f;

    public o9(int i16, p9 p9Var, int i17) {
        this.f334743d = i16;
        this.f334744e = p9Var;
        this.f334745f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        StringBuilder sb6 = new StringBuilder("update Req Interval for ");
        int i16 = this.f334743d;
        sb6.append(i16);
        sb6.append(' ');
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", sb6.toString(), null);
        p9 p9Var = this.f334744e;
        Iterator it = p9Var.f334786a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((x8) next).f335114d == i16) {
                    break;
                }
            }
        }
        x8 x8Var = (x8) next;
        int i17 = this.f334745f;
        if (x8Var != null) {
            x8Var.f335117g = i17;
        }
        Iterator it5 = p9Var.f334786a.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (((x8) next2).f335114d == i16) {
                obj = next2;
                break;
            }
        }
        x8 x8Var2 = (x8) obj;
        if (x8Var2 != null) {
            x8Var2.f335118h = SystemClock.uptimeMillis() + (i17 * 1000);
        }
        x8 x8Var3 = (x8) p9Var.f334787b.get(Integer.valueOf(i16));
        if (x8Var3 != null) {
            x8Var3.f335117g = i17;
        }
        x8 x8Var4 = (x8) p9Var.f334787b.get(Integer.valueOf(i16));
        if (x8Var4 != null) {
            x8Var4.f335118h = SystemClock.uptimeMillis() + (i17 * 1000);
        }
        p9.b(p9Var);
    }
}
