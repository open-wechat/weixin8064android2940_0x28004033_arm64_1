package com.tencent.mm.plugin.brandservice;

import android.content.Context;
import av.a2;
import av.k1;
import av.m1;
import bv4.n0;
import bv4.w;
import com.tencent.mm.app.k2;
import com.tencent.mm.plugin.biz.q;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.j0;
import com.tencent.mm.storage.x;
import com.tencent.wechat.iam.biz.y;
import cv.f1;
import cv.l1;
import cv4.b;
import java.util.HashMap;
import oh5.n;
import qo4.o;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import rj1.i;
import rj1.m;
import s53.d0;
import s53.e0;
import vs4.c;
import xj1.g;
import xj1.h;
import xu4.a0;
import xu4.c0;
import yt.h3;

@b
/* loaded from: classes9.dex */
public class a extends w {

    /* renamed from: d */
    public String f88491d;

    /* renamed from: e */
    public a0 f88492e = null;

    /* renamed from: f */
    public final k2 f88493f = new k2(this) { // from class: com.tencent.mm.plugin.brandservice.PluginBrandService$2
        @Override // com.tencent.mm.app.l2
        public void onAppBackground(String str) {
            l1 l1Var = l1.f206256a;
            if (l1.f206257b && ((Boolean) ((n) l1.f206262g).getValue()).booleanValue()) {
                u0 u0Var = t0.f344539d;
                f1 f1Var = f1.f206214d;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.w(f1Var, 3000L, null);
            }
            a2 a2Var = (a2) ((h3) n0.c(h3.class));
            if (a2Var.sa()) {
                ((t0) t0.f344539d).h(new k1(a2Var), "onAppBackground");
            }
        }

        @Override // com.tencent.mm.app.l2
        public void onAppForeground(String str) {
            l1.f206256a.a("onAppForeground");
            o oVar = o.f338546a;
            if (oVar.d()) {
                if (oVar.e() ? oVar.c().getBoolean("biz_time_preload_at_foreground", false) : false) {
                    oVar.g();
                }
            }
            j0.f183492a.l(x.f183876e);
            a2 a2Var = (a2) ((h3) n0.c(h3.class));
            if (a2Var.sa()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - q.f88451d;
                if (jCurrentTimeMillis >= a2Var.f9384s) {
                    ((t0) t0.f344539d).h(new m1(a2Var), "onAppForeground");
                    return;
                }
                u0 u0Var = t0.f344539d;
                av.l1 l1Var = new av.l1(a2Var);
                long j16 = a2Var.f9384s - jCurrentTimeMillis;
                if (j16 < 5000) {
                    j16 = 5000;
                }
                ((t0) u0Var).k(l1Var, j16, "onAppForeground");
            }
        }
    };

    public static void T0(e0 e0Var, final d0 d0Var) {
        if (c.f385908d || e0Var == null || d0Var == null) {
            return;
        }
        m.a("BrandServiceWorkerThread", new de5.n() { // from class: com.tencent.mm.plugin.brandservice.PluginBrandService$1
            /* JADX WARN: Removed duplicated region for block: B:107:0x0290  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x03c1  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x0476  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 1361
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.PluginBrandService$1.run():void");
            }
        }, 0L);
    }

    public a0 aa() {
        a0 a0Var = this.f88492e;
        if (a0Var != null) {
            return a0Var;
        }
        this.f88491d = j1.u().h() + "BizFans.db";
        if (this.f88492e == null) {
            a0 a0Var2 = new a0();
            this.f88492e = a0Var2;
            String str = this.f88491d;
            HashMap map = new HashMap();
            final xj1.m mVar = xj1.n.f424079g;
            map.put(-1124309231, new c0(mVar) { // from class: rj1.w0$$a
                @Override // xu4.c0
                public final String[] a() {
                    xj1.m mVar2 = xj1.n.f424079g;
                    return xj1.n.f424080h;
                }
            });
            final xj1.b bVar = xj1.c.f424067e;
            map.put(-76560051, new c0(bVar) { // from class: rj1.w0$$b
                @Override // xu4.c0
                public final String[] a() {
                    xj1.b bVar2 = xj1.c.f424067e;
                    return xj1.c.f424068f;
                }
            });
            final g gVar = h.f424071e;
            map.put(953052022, new c0(gVar) { // from class: rj1.w0$$c
                @Override // xu4.c0
                public final String[] a() {
                    xj1.g gVar2 = xj1.h.f424071e;
                    return xj1.h.f424072f;
                }
            });
            if (!a0Var2.x(str, map, true, true)) {
                m2.e("MicroMsg.PluginBrandService", "Biz Fans db init failed!", null);
            }
        }
        return this.f88492e;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        this.f88493f.alive();
        so4.b.b(new f0(), "//mpfast");
        so4.b.b(new i(), "//biz");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        this.f88493f.dead();
        y yVar = gk1.h.f247862a;
        if (gk1.n.f247871a.a()) {
            gk1.h.f247862a.e("biz_publish_personal_center_event");
        }
        a0 a0Var = this.f88492e;
        if (a0Var != null) {
            a0Var.p(null);
        }
    }
}
