package o94;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.events.TopStoryEvent;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.topstory.ui.home.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.y2;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.unit_rc.BaseObjectDef;
import dz0.w6;
import gf5.po;
import java.util.HashMap;
import kotlinx.coroutines.y0;
import mh4.e3;
import n53.p1;
import nt0.kc;
import pp2.f5;
import pp2.ka;
import qp4.m1;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import urgen.ur_54A4.UR_1007;
import urgen.ur_54A4.UR_76CA;
import wa0.h0;
import wq4.lk2;
import xa0.g0;

@cv4.b
/* loaded from: classes2.dex */
public class p extends bv4.w implements o {

    /* renamed from: e */
    public volatile m2 f317441e;

    /* renamed from: g */
    public n f317443g;

    /* renamed from: d */
    public int f317440d = 2;

    /* renamed from: f */
    public final HashMap f317442f = new HashMap();

    public m2 aa() {
        if (this.f317441e == null) {
            synchronized (this) {
                if (this.f317441e == null) {
                    this.f317441e = new m2();
                }
            }
        }
        return this.f317441e;
    }

    public void da() {
        if (((Boolean) ((oh5.n) ((m53.q) ((n00.m) n0.c(n00.m.class))).f302717e).getValue()).booleanValue()) {
            ((t0) t0.f344539d).A("MicroMsg.TopStory.PluginTopStoryUI");
            if (!((Boolean) ((oh5.n) ((m53.q) ((n00.m) n0.c(n00.m.class))).f302719g).getValue()).booleanValue()) {
                u0 u0Var = t0.f344539d;
                Runnable runnable = new Runnable() { // from class: o94.p$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f317445d.fa();
                    }
                };
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(runnable, 1000L, false);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.PluginTopStoryUI", "LongVideo-Trace, optimize thread wait", null);
            u0 u0Var2 = t0.f344539d;
            Runnable runnable2 = new Runnable() { // from class: o94.p$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f317444d.fa();
                }
            };
            t0 t0Var2 = (t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(runnable2, 500L, false);
        }
    }

    public final void fa() {
        po poVar;
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
        lk2 lk2Var = (raVarI0 == null || !raVarI0.l1()) ? null : raVarI0.field_ctrInfo;
        if (lk2Var != null) {
            try {
                poVar = new po();
                try {
                    poVar.parseFrom(lk2Var.toByteArray());
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
        } else {
            poVar = null;
        }
        UR_1007.UR_29C5(((p1) p1.f308979d.a()).getCppPointer(), poVar != null ? poVar.toByteArray() : null);
        m53.q qVar = (m53.q) ((n00.m) n0.c(n00.m.class));
        qVar.getClass();
        if (((h0) ((g0) n0.c(g0.class))).ma() && ((xe2.f) ((ka) n0.c(ka.class))).aa()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - qVar.f302716d <= 3000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongVideoFeedsPrefetchService", "LongVideo-Trace, MIN_CHECK_INTERVAL fail, just return", null);
                return;
            }
            if (we2.u0.f391426a.k()) {
                kotlinx.coroutines.l.d(y0.b(), null, null, new m53.p(null), 3, null);
            }
            int i16 = n53.u.f309004d;
            BaseObjectDef baseObjectDefUR_AFBA = UR_76CA.UR_AFBA();
            kotlin.jvm.internal.o.e(baseObjectDefUR_AFBA, "null cannot be cast to non-null type com.tencent.mm.plugin.mega_video.ur.LongVideoFeedsPrefetchService");
            n53.s sVar = (n53.s) baseObjectDefUR_AFBA;
            if (UR_76CA.UR_A6D0(((n53.u) sVar).getCppPointer())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongVideoFeedsPrefetchService", "LongVideo-Trace, is doing prefetch, just return", null);
                return;
            }
            qVar.f302716d = jCurrentTimeMillis;
            StringBuilder sb6 = new StringBuilder("LongVideo-Trace, try call prefetch redDotCtrlInfo[business_type:");
            sb6.append(lk2Var != null ? Integer.valueOf(lk2Var.f404153z) : null);
            sb6.append(", uuid:");
            sb6.append(lk2Var != null ? lk2Var.f404151x : null);
            sb6.append(']');
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongVideoFeedsPrefetchService", sb6.toString(), null);
            ((t0) t0.f344539d).q(new m53.o(qVar, sVar, lk2Var), "MicroMsg.LongVideoFeedsPrefetchService");
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        boolean z16;
        long jT = j1.u().d().t(y2.USERINFO_TOP_STORY_HOME_UI_TIMESTAMP_LONG, 0L);
        if (kc.c() - jT <= 259200000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.PluginTopStoryUI", "Use TopStory In Three Days %s", m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, jT / 1000));
            e3.e(23);
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            x3.i(new r(this), 5000L);
        }
        ot4.d.b(new q(this), "TopStory.LoadHomeCacheData");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.f317441e = null;
        wu0.g gVar = u.f317452a;
        TopStoryEvent topStoryEvent = new TopStoryEvent();
        topStoryEvent.f52237g.f212353a = 4;
        topStoryEvent.e();
        so4.b.c("//topstory");
        this.f317442f.clear();
    }
}
