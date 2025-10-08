package qo4;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: b */
    public static boolean f338547b;

    /* renamed from: a */
    public static final o f338546a = new o();

    /* renamed from: c */
    public static final oh5.g f338548c = oh5.h.a(i.f338520d);

    /* renamed from: d */
    public static final oh5.g f338549d = oh5.h.a(l.f338535d);

    /* renamed from: e */
    public static final oh5.g f338550e = oh5.h.a(c.f338478d);

    /* renamed from: f */
    public static final oh5.g f338551f = oh5.h.a(n.f338541d);

    /* renamed from: g */
    public static final oh5.g f338552g = oh5.h.a(j.f338525d);

    public static final void a(o oVar) {
        if (com.tencent.mm.storage.i1.f183474d) {
            oVar.b().clear();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "isInTimeLine clear", null);
            return;
        }
        String str = (String) oVar.b().pollFirst();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "residue url count = " + oVar.b().size() + ", current download url = " + str, null);
        if (x8.K0(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        oh5.g gVar = f338549d;
        Integer num = (Integer) ((ConcurrentHashMap) ((oh5.n) gVar).getValue()).get(Long.valueOf(jCurrentTimeMillis));
        if (num == null) {
            num = 0;
        }
        if (num.intValue() > oVar.c().getInt("biz_time_line_pic_limit_minute", 60)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "download too much in one minute, count:%d", num);
            return;
        }
        long j16 = oVar.c().getLong("biz_time_line_pic_download_gap", 200L);
        String strB = vj.c.b(str, 1, true);
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417305z = new xp4.m0(0);
        fVar.f417285f = au.a.b(strB);
        wu0.g gVarA = fVar.a();
        ((ConcurrentHashMap) ((oh5.n) gVar).getValue()).put(Long.valueOf(jCurrentTimeMillis), Integer.valueOf(num.intValue() + 1));
        x3.h(new h(strB, gVarA, j16));
    }

    public final ConcurrentLinkedDeque b() {
        return (ConcurrentLinkedDeque) ((oh5.n) f338548c).getValue();
    }

    public final r4 c() {
        return (r4) ((oh5.n) f338552g).getValue();
    }

    public final boolean d() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_time_line_img_preload, 1) == 1;
    }

    public final boolean e() {
        if (com.tencent.mm.storage.i1.f183474d) {
            return false;
        }
        return c().getBoolean("biz_time_line_need_preload", false);
    }

    public final void f() {
        if (com.tencent.mm.storage.i1.f183474d) {
            return;
        }
        if (f338547b) {
            try {
                f338547b = false;
                e4 e4Var = (e4) ((oh5.n) f338551f).getValue();
                long j16 = c().getLong("biz_time_line_msg_sync_gap", 500L);
                e4Var.c(j16, j16);
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizImagePreloadStrategy", e16.getMessage(), null);
            }
        }
        f338547b = false;
        ((rd5.t0) rd5.t0.f344539d).g(k.f338528d);
    }

    public final void g() {
        if (d() && e()) {
            if (System.currentTimeMillis() - c().getLong("biz_time_line_need_last_load_time", 0L) <= c().getInt("biz_time_line_need_preload_interval", CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "tryDownloadTopNImage delta <= interval", null);
                return;
            }
            try {
                oh5.g gVar = f338551f;
                if (!((e4) ((oh5.n) gVar).getValue()).e()) {
                    ((e4) ((oh5.n) gVar).getValue()).d();
                }
                f338547b = false;
                e4 e4Var = (e4) ((oh5.n) gVar).getValue();
                long j16 = c().getLong("biz_time_line_msg_sync_gap", 500L);
                e4Var.c(j16, j16);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizImagePreloadStrategy", e16.getMessage(), null);
            }
        }
    }
}
