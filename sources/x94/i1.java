package x94;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.na6;

/* loaded from: classes14.dex */
public class i1 implements dm.m {

    /* renamed from: d, reason: collision with root package name */
    public boolean f421694d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f421695e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f421696f;

    public i1(l1 l1Var, d1 d1Var) {
        this.f421696f = l1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4 A[PHI: r8
  0x00d4: PHI (r8v6 int) = (r8v0 int), (r8v1 int) binds: [B:38:0x00d2, B:41:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0164 A[EDGE_INSN: B:60:0x0164->B:49:0x0164 BREAK  A[LOOP:2: B:31:0x0090->B:61:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[LOOP:2: B:31:0x0090->B:61:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x94.i1.a():void");
    }

    @Override // dm.m
    public void e(String str, int i16, dm.g gVar) {
        boolean z16 = 1 >= m2.g();
        l1 l1Var = this.f421696f;
        if (z16 && l1Var.f421718h) {
            l1Var.f421718h = false;
            i16 = 404;
        }
        m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "onFinish %s %d", str, Integer.valueOf(i16));
        b bVar = l1Var.f421720j;
        if (bVar != null) {
            r0 r0VarQ4 = bVar.Q4();
            Map map = r0VarQ4.f421741c;
            if (map.containsKey(str)) {
                na6 na6Var = (na6) map.get(str);
                if (i16 == 0) {
                    na6Var.f405543d = str;
                    long j16 = na6Var.f405546g;
                    na6Var.f405544e = j16;
                    na6Var.f405545f = r0VarQ4.a(j16, j16);
                    map.put(str, na6Var);
                }
                m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "onCurrentVideoDownloadFinish onFinish %s %d %s %d", str, Long.valueOf(na6Var.f405545f), x8.h0(na6Var.f405544e, 100.0d), Integer.valueOf(i16));
            }
        }
        try {
            h94.d0.c(l1Var.f421720j.s4().d(l1Var.f421720j.S2()), 2, i16, z0.c(), gVar);
        } catch (Exception unused) {
        }
        x3.h(new h1(this, str, i16));
    }

    @Override // dm.m
    public void f(String str, long j16, long j17) {
        l1 l1Var = this.f421696f;
        b bVar = l1Var.f421720j;
        if (bVar != null) {
            r0 r0VarQ4 = bVar.Q4();
            Map map = r0VarQ4.f421741c;
            if (map.containsKey(str)) {
                na6 na6Var = (na6) map.get(str);
                na6Var.f405543d = str;
                na6Var.f405546g = j17;
                na6Var.f405544e = j16;
                na6Var.f405545f = r0VarQ4.a(j16, j17);
                map.put(str, na6Var);
            }
            j94.d dVar = l1Var.f421720j.q4().f421618f;
            if (dVar != null) {
                dVar.f278722w = j17;
            }
        }
        x3.h(new g1(this, str, j16, j17));
    }

    @Override // dm.m
    public void onDataAvailable(String str, long j16, long j17) {
        x3.h(new f1(this, str, j16, j17));
    }

    @Override // dm.m
    public void onM3U8Ready(String str, String str2) {
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        if (this.f421694d) {
            return;
        }
        this.f421694d = true;
        l1 l1Var = this.f421696f;
        if (l1Var.f421720j != null) {
            com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class);
            String str2 = l1Var.f421720j.B4() + str + ".mp4";
            ((n90.e) oVar).getClass();
            x3.h(new e1(this, j16, j17, com.tencent.mm.plugin.sight.base.e.c(str2, true), videoInfo, str));
        }
    }
}
