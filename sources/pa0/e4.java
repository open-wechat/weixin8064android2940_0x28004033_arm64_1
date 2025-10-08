package pa0;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import gf5.ay;
import gf5.h20;
import gf5.jx;
import gf5.kb0;
import gf5.q20;
import vj.j9;
import vj.q8;
import wq4.kq2;

@cv4.b
/* loaded from: classes9.dex */
public final class e4 extends bv4.w implements j9 {

    /* renamed from: d, reason: collision with root package name */
    public Boolean f325950d;

    /* renamed from: e, reason: collision with root package name */
    public long f325951e;

    /* renamed from: f, reason: collision with root package name */
    public q20 f325952f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f325953g = oh5.h.a(d4.f325945d);

    public final String aa(Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(R.string.mc_);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public q20 da(com.tencent.mm.protobuf.g gVar) {
        q20 q20Var;
        ay ayVarB;
        jx jxVarB;
        if (gVar != null) {
            try {
                if (gVar.f181696a.length > 0) {
                    kq2 kq2Var = new kq2();
                    kq2Var.parseFrom(gVar.g());
                    if (kq2Var.getByteString(4) == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingTaskBarRecommendService", "parseTaskBarRecommendData byPassCustomInfo null", null);
                    } else {
                        h20 h20Var = new h20();
                        com.tencent.mm.protobuf.g byteString = kq2Var.getByteString(4);
                        if (byteString != null) {
                            h20Var.parseFrom(byteString.f181696a);
                        }
                        q20Var = h20Var.f240517m[5] ? h20Var.f240515h : new q20();
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingTaskBarRecommendService", th6, "parseTaskBarRecommendData exception", new Object[0]);
            }
            q20Var = null;
        } else {
            q20Var = null;
        }
        StringBuilder sb6 = new StringBuilder("handleTaskBarRecommendResp categoryId: ");
        sb6.append((q20Var == null || (ayVarB = q20Var.b()) == null || (jxVarB = ayVarB.b()) == null) ? null : jxVarB.c());
        sb6.append(", isPersonalizedRecommend: ");
        sb6.append(q20Var != null ? Boolean.valueOf(q20Var.f243534g) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingTaskBarRecommendService", sb6.toString(), null);
        if (q20Var != null) {
            ((z2) ((q8) bv4.n0.c(q8.class))).Ma(Boolean.valueOf(q20Var.f243534g), (kotlin.jvm.internal.o.b(((z2) ((q8) bv4.n0.c(q8.class))).Ia(), Boolean.valueOf(q20Var.f243534g)) && y84.a.f432916a.a("key_recommend_loaded", false)) ? false : true);
            String strC = q20Var.b().b().c();
            if (!(strC == null || strC.length() == 0)) {
                y84.a aVar = y84.a.f432916a;
                aVar.g("key_recommend_loaded", true);
                try {
                    this.f325952f = q20Var;
                    aVar.h("key_taskbar_recommend_data", q20Var.toByteArray());
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingTaskBarRecommendService", th7, "saveTaskBarRecommendData exception", new Object[0]);
                }
            }
            fa(Long.valueOf(System.currentTimeMillis()));
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            oh5.g gVar2 = this.f325953g;
            fa(Long.valueOf((jCurrentTimeMillis - ((Number) ((oh5.n) gVar2).getValue()).longValue()) + Math.min(((Number) ((oh5.n) gVar2).getValue()).longValue(), 300000L)));
        }
        return q20Var;
    }

    public final void fa(Long l16) {
        if (l16 == null) {
            this.f325951e = 0L;
            y84.a.f432916a.f("key_sync_recommend");
            return;
        }
        this.f325951e = l16.longValue();
        y84.a aVar = y84.a.f432916a;
        long jLongValue = l16.longValue();
        if (!y84.a.f432918c) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingLocalStorage", "not init", null);
            return;
        }
        r4 r4Var = y84.a.f432917b;
        if (r4Var != null) {
            r4Var.putLong("key_sync_recommend", jLongValue);
        }
    }

    public void ga(kb0 kb0Var) {
        if (kb0Var == null) {
            y84.a.f432916a.f("key_task_bar_play_item");
        } else {
            y84.a.f432916a.h("key_task_bar_play_item", kb0Var.toByteArray());
        }
    }

    public void ma(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
        if (!bi1.f0.f16256a.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingTaskBarRecommendService", "syncTaskBarRecommendData style not recommend, ignore", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new c4(this, source), "TingSyncRecommend");
    }
}
