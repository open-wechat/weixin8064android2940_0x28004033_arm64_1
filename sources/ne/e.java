package ne;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f310541d;

    public e(int i16) {
        this.f310541d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ke.d1 d1Var = ke.d1.f288582a;
        int i16 = this.f310541d;
        synchronized (d1Var) {
            Long l16 = (Long) ke.d1.f288584c.get(Integer.valueOf(i16));
            if (l16 == null) {
                l16 = 0L;
            }
            ke.b1 b1Var = (ke.b1) ke.d1.f288583b.get(Long.valueOf(l16.longValue()));
            if (b1Var == null) {
                m2.e("SkylineManager", "destroyFlutter id:" + i16 + " fail", null);
                return;
            }
            b1Var.a(i16);
            m2.j("SkylineManager", "destroyFlutter id:" + i16, null);
            if (b1Var.f288567e == i16) {
                m2.j("SkylineManager", "destroyFlutter id:" + i16 + " ignore, return", null);
                return;
            }
            if (b1Var.f288568f.contains(Integer.valueOf(i16))) {
                b1Var.f288568f.remove(Integer.valueOf(i16));
                ke.d1.f288585d.remove(Integer.valueOf(i16));
                SkylineLogic.destroyFlutterEngine(i16);
            } else {
                m2.s("SkylineManager", "destroyFlutter id:" + i16 + " fail, return", null);
            }
        }
    }
}
