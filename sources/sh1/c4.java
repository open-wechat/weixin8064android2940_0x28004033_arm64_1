package sh1;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final /* synthetic */ class c4 extends kotlin.jvm.internal.m implements di5.l {
    public c4(Object obj) {
        super(1, obj, k4.class, "notifyTaskChanged", "notifyTaskChanged(J)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        k4 k4Var = (k4) this.receiver;
        Iterator it = k4Var.f356291e.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == jLongValue) {
                break;
            }
            i16++;
        }
        if (i16 >= 0) {
            k4Var.notifyItemChanged(i16);
        }
        return oh5.f0.f319900a;
    }
}
