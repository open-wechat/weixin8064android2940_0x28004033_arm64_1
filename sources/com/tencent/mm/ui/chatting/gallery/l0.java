package com.tencent.mm.ui.chatting.gallery;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import wq4.rb3;

/* loaded from: classes3.dex */
public class l0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn0.g1 f189083a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189084b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference f189085c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f189086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f189087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f189088f;

    public l0(rn0.g1 g1Var, com.tencent.mm.storage.i8 i8Var, WeakReference weakReference, int i16, aw0.t2 t2Var, boolean z16) {
        this.f189083a = g1Var;
        this.f189084b = i8Var;
        this.f189085c = weakReference;
        this.f189086d = i16;
        this.f189087e = t2Var;
        this.f189088f = z16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ImageGalleryUI imageGalleryUI;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video", "MP_VIDEO_ERROR  end do exchange video link fail %d/%d %s", Integer.valueOf(i17), Integer.valueOf(i16), str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video", "MP_VIDEO  end do exchange video link success", null);
        rb3 resp = (rb3) oVar.f66621b.f66604a;
        ra raVar = ra.f189311a;
        rn0.g1 g1Var = this.f189083a;
        com.tencent.mm.storage.i8 i8Var = this.f189084b;
        String key = g1Var.c(i8Var.I0());
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("MpShareVideoPlayInfo");
        r4VarM.x(key.concat("VideoSize"), resp.f408939g);
        r4VarM.x(key.concat("block"), resp.f408937e);
        r4VarM.A(key.concat("errMsg"), resp.f408938f);
        nt0.i2 i2VarC = nt0.k2.d().c(key, true);
        i2VarC.k("PlayUrl", resp.f408936d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty("SaveTime")) {
            ((nt0.h2) i2VarC.f314265a).put("SaveTime", Long.valueOf(jCurrentTimeMillis));
        }
        WeakReference weakReference = this.f189085c;
        if (weakReference.get() != null) {
            n0 n0Var = ((m0) weakReference.get()).f188867d;
            if ((n0Var == null || (imageGalleryUI = n0Var.f189142g) == null) ? true : imageGalleryUI.isFinishing()) {
                return;
            }
            m0 m0Var = (m0) weakReference.get();
            int i18 = this.f189086d;
            ga gaVarJ = m0Var.j(i18);
            int i19 = resp.f408937e;
            aw0.t2 t2Var = this.f189087e;
            if (i19 == 1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video", "doGetPlayUrl block %s", resp.f408938f);
                m0Var.x(m0Var.j(i18));
                com.tencent.mm.vfs.w6.h(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), false));
                t2Var.p(111);
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().A(t2Var);
                if (m0Var.f188867d.v() == gaVarJ) {
                    m0Var.w(gaVarJ, resp.f408938f);
                    return;
                }
                return;
            }
            boolean z16 = this.f189088f;
            if (!z16) {
                t2Var.f9976m = resp.f408939g;
                t2Var.E.f411249d = resp.f408936d;
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().A(t2Var);
            }
            if (z16 || m0Var.f188867d.v() != gaVarJ || m0Var.f188867d.f189142g.p8()) {
                return;
            }
            m0Var.z(i8Var, i18);
        }
    }
}
