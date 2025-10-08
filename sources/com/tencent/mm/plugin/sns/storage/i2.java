package com.tencent.mm.plugin.sns.storage;

import aw0.b3;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.Iterator;
import wq4.q84;

/* loaded from: classes4.dex */
public final class i2 {

    /* renamed from: a */
    public static final i2 f156294a = new i2();

    public final void a(SnsInfo info) {
        SnsMethodCalculate.markStartTimeMs("cleanLocalResource", "com.tencent.mm.plugin.sns.storage.SnsResourceManager");
        kotlin.jvm.internal.o.g(info, "info");
        String strT0 = pw3.x0.t0(info.field_snsId);
        TimeLineObject timeLine = info.getTimeLine();
        kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
        for (q84 q84Var : dx3.f.a(timeLine)) {
            String strD = f6.d(l4.ga(), q84Var.f408099d);
            kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
            vc5.g.c("MicroMsg.SnsResourceManager", "snsIdStr:" + strT0 + " clean media:" + q84Var.f408099d);
            int i16 = q84Var.f408100e;
            if (i16 == 2) {
                String str = strD + pw3.x0.W(q84Var);
                String str2 = strD + pw3.x0.L(q84Var);
                String str3 = strD + pw3.x0.Y(q84Var);
                String str4 = strD + pw3.x0.c0(q84Var);
                kk3.c0 c0Var = kk3.c0.f290904a;
                c0Var.j(str);
                c0Var.j(str2);
                c0Var.j(str3);
                c0Var.j(str4);
            } else if (i16 == 4 || i16 == 6) {
                String strW = pw3.x0.W(q84Var);
                kk3.c0.f290904a.j(strD + strW);
                Iterator it = b3.n(q84Var.f408099d).iterator();
                while (it.hasNext()) {
                    aw0.t2 t2Var = (aw0.t2) it.next();
                    kk3.c0.f290904a.j(t2Var.C);
                    b3.d(t2Var.d());
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("cleanLocalResource", "com.tencent.mm.plugin.sns.storage.SnsResourceManager");
    }
}
