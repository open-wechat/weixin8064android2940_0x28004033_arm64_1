package com.tencent.mm.ui.chatting.gallery;

import android.app.Activity;
import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class m0 extends e implements t64.t {

    /* renamed from: i */
    public static rn0.g1 f189109i;

    /* renamed from: e */
    public wy4.p f189110e;

    /* renamed from: f */
    public wy4.p f189111f;

    /* renamed from: g */
    public final Map f189112g;

    /* renamed from: h */
    public int f189113h;

    public m0(n0 n0Var) {
        super(n0Var);
        this.f189110e = null;
        this.f189111f = null;
        this.f189112g = new HashMap();
        this.f189113h = 0;
        f189109i = null;
    }

    public static com.tencent.mm.storage.i8 o(String str, Activity activity) {
        rn0.g1 g1Var;
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.setType(486539313);
        i8Var.G1(str);
        i8Var.f183484a2 = true;
        if (f189109i == null) {
            byte[] byteArrayExtra = activity.getIntent().getByteArrayExtra("img_gallery_mp_share_video_info");
            if (com.tencent.mm.sdk.platformtools.x8.M0(byteArrayExtra)) {
                g1Var = null;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video", "initMPShareVideoInfo data is null", null);
                activity.finish();
            } else {
                try {
                    rn0.g1 g1Var2 = new rn0.g1();
                    g1Var2.parseFrom(byteArrayExtra);
                    f189109i = g1Var2;
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video", "initMPShareVideoInfo ex %s", e16.getMessage());
                    activity.finish();
                }
                g1Var = f189109i;
            }
        } else {
            g1Var = f189109i;
        }
        i8Var.Z1 = g1Var;
        i8Var.m1(activity.getIntent().getStringExtra("img_gallery_path"));
        return i8Var;
    }

    public static rn0.g1 r(com.tencent.mm.storage.i8 i8Var) {
        rn0.g1 g1Var;
        if (i8Var.G2()) {
            return new rn0.g1().b(i8Var.Z1);
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video", "getVideoInfo content is null", null);
            return null;
        }
        rn0.f fVar = (rn0.f) qVarU.x(rn0.f.class);
        if (fVar == null || (g1Var = fVar.f347265l) == null) {
            return null;
        }
        return g1Var;
    }

    public static aw0.t2 s(com.tencent.mm.storage.i8 i8Var) {
        if (!n0.O(i8Var)) {
            return null;
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        return aw0.b3.g(strI0);
    }

    public static aw0.t2 t(com.tencent.mm.storage.i8 i8Var) {
        aw0.t2 t2VarS = s(i8Var);
        if (t2VarS != null) {
            return t2VarS;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "insert video info:" + i8Var.toString(), null);
        aw0.t2 t2Var = new aw0.t2();
        t2Var.f9980q = i8Var.V0();
        t2Var.f9961a = i8Var.I0();
        t2Var.f9973j = i8Var.getCreateTime() <= 0 ? System.currentTimeMillis() : i8Var.getCreateTime();
        t2Var.f9965c = i8Var.P0();
        t2Var.f9986w = i8Var.j();
        t2Var.f9977n = i8Var.getMsgId();
        t2Var.n(i8Var.V0());
        rn0.g1 g1VarR = r(i8Var);
        if (g1VarR != null) {
            if (TextUtils.isEmpty(i8Var.I0())) {
                String strV0 = i8Var.V0();
                rj.l lVar = aw0.u2.f10015c;
                String strA = aw0.a3.a(strV0);
                if (!sn0.g0.U0.i()) {
                    i8Var.m1(strA);
                }
                ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
            }
            t2Var.f9961a = i8Var.I0();
            String strA2 = ra.f189311a.a(g1VarR.c(i8Var.I0()));
            String str = g1VarR.f399815e;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            t2Var.q(strA2 == null ? str : strA2, g1VarR.f399819i, g1VarR.f399817g, g1VarR.f399814d, "", "", "");
            t2Var.p(111);
        }
        ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
        aw0.m2.ya().u(t2Var);
        return t2Var;
    }

    @Override // t64.t
    public void a(Long l16, long j16, long j17, boolean z16) {
        if (l16 == null || !z16) {
            return;
        }
        if (k.f189055a.a(l16.longValue()) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onFinishDownload, downloader is null, ignore it", null);
            return;
        }
        n0 n0Var = this.f188867d;
        if (n0Var == null || n0Var.f189142g == null || this.f189113h != 0) {
            return;
        }
        if (l16.longValue() == n0Var.w().getMsgId() && j17 > 0) {
            int iRound = Math.round((j16 * 100.0f) / j17);
            ImageGalleryUI imageGalleryUI = this.f188867d.f189142g;
            imageGalleryUI.getClass();
            ft2.p0.m().c(new m7(imageGalleryUI, iRound));
        }
    }

    @Override // t64.t
    public void b(Long l16, long j16, long j17, boolean z16) {
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onDataAvailable, it's not origin video task, return", null);
    }

    @Override // t64.t
    public void c(Long l16, int i16, boolean z16) {
        ga gaVarV;
        if (l16 == null || !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onFinishDownload, it's not origin video task, return", null);
            return;
        }
        k kVar = k.f189055a;
        boolean zB = kVar.b(l16.longValue());
        t64.k kVarC = kVar.c(l16.longValue());
        if (kVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onFinishDownload, downloader is null, ignore it", null);
            return;
        }
        kVarC.f361790l = null;
        n0 n0Var = this.f188867d;
        if (n0Var == null || n0Var.f189142g == null) {
            return;
        }
        com.tencent.mm.storage.i8 i8VarW = n0Var.w();
        if (l16.longValue() != i8VarW.getMsgId() || (gaVarV = this.f188867d.v()) == null || gaVarV.f188966p == null) {
            return;
        }
        wy4.p pVar = this.f189111f;
        if (pVar != null) {
            pVar.f418202g.f58682l = fi5.d.c((System.currentTimeMillis() - pVar.f418201f) / 1000.0f);
            this.f189111f.a();
            this.f189111f = null;
        }
        gaVarV.f188951a.post(new k0(this, i16, zB, gaVarV, i8VarW));
    }

    @Override // t64.t
    public void d(Long l16, boolean z16) {
        if (l16 == null || z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onStopDownload, it's not origin video task, return", null);
    }

    @Override // t64.t
    public void e(Long l16, long j16, long j17, boolean z16) {
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onMoovReady, it's not origin video task, return", null);
    }

    @Override // t64.t
    public void g(Long l16, boolean z16) {
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "onStartDownload, it's not origin video task, return", null);
    }

    public abstract void m(com.tencent.mm.storage.i8 i8Var);

    public abstract void n();

    public void u(ga gaVar) {
        if (gaVar != null) {
            gaVar.d();
            gaVar.d();
            gaVar.f188969s.setVisibility(8);
        }
    }

    abstract void v(int i16);

    public abstract void w(ga gaVar, String str);

    public abstract void x(ga gaVar);

    abstract void y();

    public abstract void z(com.tencent.mm.storage.i8 i8Var, int i16);
}
