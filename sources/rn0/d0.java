package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class d0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f347246a = new d0();

    @Override // e65.e
    public final void a(Object obj) {
        r3 r3Var = e0.f347253a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e0.f347253a = null;
        e0.f347254b = false;
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            int i16 = n0Var.f347374a;
            if (i16 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 15, 1L, false);
            } else if (i16 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 12, 1L, false);
            } else if (i16 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 14, 1L, false);
            }
            m2.e("MicroMsg.AppMsgBizClickHandler", n0Var.f347375b, null);
        }
    }
}
