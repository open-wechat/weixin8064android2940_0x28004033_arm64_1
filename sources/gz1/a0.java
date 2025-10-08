package gz1;

import bv4.n0;
import com.tencent.mm.autogen.events.SnsBehaviorNotifyFinderEvent;
import dz0.w6;
import pp2.f5;

/* loaded from: classes4.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsBehaviorNotifyFinderEvent f257116d;

    public a0(b0 b0Var, SnsBehaviorNotifyFinderEvent snsBehaviorNotifyFinderEvent) {
        this.f257116d = snsBehaviorNotifyFinderEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f257116d.f52142g.f213193a;
        if (i16 == 1) {
            ((w6) ((f5) n0.c(f5.class))).N.e(289389053, 15);
            return;
        }
        if (i16 == 2) {
            ((w6) ((f5) n0.c(f5.class))).N.e(289389053, 16);
        } else if (i16 == 3) {
            ((w6) ((f5) n0.c(f5.class))).N.e(289389053, 17);
        } else {
            if (i16 != 4) {
                return;
            }
            ((w6) ((f5) n0.c(f5.class))).N.e(289389053, 18);
        }
    }
}
