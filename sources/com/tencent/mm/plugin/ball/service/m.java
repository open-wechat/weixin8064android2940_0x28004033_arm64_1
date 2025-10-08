package com.tencent.mm.plugin.ball.service;

import android.view.View;
import com.tencent.mm.R;
import java.util.Map;

/* loaded from: classes12.dex */
public final class m implements zh1.u {

    /* renamed from: c */
    public static final oh5.g f87773c;

    /* renamed from: a */
    public volatile l f87774a;

    /* renamed from: b */
    public Boolean f87775b;

    static {
        new k(null);
        f87773c = oh5.h.b(oh5.i.f319903d, j.f87748d);
    }

    @Override // zh1.u
    public void a(long j16, int i16) {
        if (this.f87775b == null) {
            this.f87775b = Boolean.TRUE;
        }
        if (kotlin.jvm.internal.o.b(this.f87775b, Boolean.FALSE)) {
            return;
        }
        if (this.f87774a == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20041, -1, 0, 0);
            return;
        }
        try {
            l lVar = this.f87774a;
            kotlin.jvm.internal.o.d(lVar);
            long j17 = j16 - lVar.f87772d;
            l lVar2 = this.f87774a;
            kotlin.jvm.internal.o.d(lVar2);
            if (lVar2.f87770b) {
                i16 = 4;
            } else {
                l lVar3 = this.f87774a;
                kotlin.jvm.internal.o.d(lVar3);
                if (!lVar3.f87771c) {
                    i16 = 3;
                }
            }
            kotlin.jvm.internal.o.d(this.f87774a);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            l lVar4 = this.f87774a;
            kotlin.jvm.internal.o.d(lVar4);
            g0Var.c(20041, 0, Integer.valueOf(i16), Long.valueOf(j17), Integer.valueOf(lVar4.f87769a));
            this.f87774a = null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallReportService", e16, "onEnterChattingFromNotification exception", new Object[0]);
            this.f87774a = null;
        }
    }

    @Override // zh1.u
    public void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallReportService", "markWechatForeground %b", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        this.f87774a = null;
    }

    @Override // zh1.u
    public void c(View view, Map map, Long l16) {
        kotlin.jvm.internal.o.g(view, "view");
        view.toString();
        View viewFindViewById = view.findViewById(R.id.h62);
        if (viewFindViewById != null) {
            viewFindViewById.hasOnClickListeners();
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar).Wc(view);
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(view, "float_win_btn");
        if (l16 != null) {
            aVar.Fe(view, l16.toString());
        }
        aVar.ae(view, 40, 33488);
        aVar.Xd(view, map);
    }

    @Override // zh1.u
    public void d(int i16, boolean z16, boolean z17) {
        this.f87774a = new l(i16, z16, z17, System.currentTimeMillis());
    }
}
