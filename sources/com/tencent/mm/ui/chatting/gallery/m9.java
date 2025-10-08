package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;

/* loaded from: classes3.dex */
public final class m9 implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public int f189137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f189138e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w9 f189139f;

    public m9(n0 n0Var, w9 w9Var) {
        this.f189138e = n0Var;
        this.f189139f = w9Var;
    }

    @Override // oq3.e
    public void a(int i16) throws Throwable {
        n0 n0Var = this.f189138e;
        ga gaVarV = n0Var.v();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVarV.f188966p;
        kotlin.jvm.internal.o.e(w3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
        d74.d dVar = (d74.d) w3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onSeekTo(" + i16 + ')', null);
        gaVarV.d();
        gaVarV.f188965o.setVisibility(8);
        boolean zE = dVar.e();
        ImageGalleryUI imageGalleryUI = n0Var.f189142g;
        w9 w9Var = this.f189139f;
        if (zE) {
            dVar.setOnSeekCompleteCallback(new l9(w9Var, gaVarV));
            dVar.a(i16 * 1000, true);
        } else {
            com.tencent.mm.storage.i8 i8VarW = n0Var.w();
            if (i8VarW != null && i8VarW.isVideo()) {
                aw0.b3.y(i8VarW.I0(), i16 * 1000, dVar.getIsOnlineVideo());
            }
            int iA7 = imageGalleryUI.A7();
            n0Var.f189148p.z(n0Var.y(iA7), iA7);
        }
        imageGalleryUI.getClass();
        com.tencent.mm.storage.i8 i8VarW2 = n0Var.w();
        if (i8VarW2 != null && i8VarW2.P2()) {
            imageGalleryUI.f188711z.c(i8VarW2, 13);
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_video_seek_bar_new_enable, 1) == 1) {
            w9Var.f189503z = i16 * 1000;
            oh5.l[] lVarArr = new oh5.l[6];
            lVarArr[0] = new oh5.l("playeridentifier", Long.valueOf(wy4.p.f418194p));
            lVarArr[1] = new oh5.l("chat_username", imageGalleryUI.f188629e);
            lVarArr[2] = new oh5.l("msgid", Long.valueOf(imageGalleryUI.I1));
            lVarArr[3] = new oh5.l("chat_type", Integer.valueOf(com.tencent.mm.storage.d3.A4(imageGalleryUI.f188629e) ? 2 : 1));
            lVarArr[4] = new oh5.l("report_scene", Integer.valueOf(wy4.p.f418195q));
            lVarArr[5] = new oh5.l("drag_process_type", Integer.valueOf(this.f189137d));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("video_drag_process", ph5.c1.j(lVarArr), 31762);
        }
        imageGalleryUI.P8(true, imageGalleryUI.A7());
    }

    @Override // oq3.e
    public void b() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_video_seek_bar_new_enable, 1) == 1;
        w9 w9Var = this.f189139f;
        n0 n0Var = this.f189138e;
        if (z16) {
            this.f189137d = n0Var.f189142g.m8() ? 1 : 2;
            if (n0Var.v() != null) {
                w9Var.A += Math.abs(r0.f188966p.getCurrentPosition() - w9Var.f189503z);
                w9Var.f189503z = r0.f188966p.getCurrentPosition();
            }
        } else {
            ga gaVarV = n0Var.v();
            if (gaVarV != null) {
                gaVarV.d();
                ((ThumbPlayerViewContainer) gaVarV.f188966p).pause();
                w9Var.L(gaVarV, false);
                kotlinx.coroutines.q2 q2Var = w9Var.f189492o;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
            }
        }
        ImageGalleryUI imageGalleryUI = n0Var.f189142g;
        imageGalleryUI.P8(false, imageGalleryUI.A7());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onSeekPre", null);
    }

    @Override // oq3.e
    public void d(int i16) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_c2c_video_seek_bar_new_enable, 1) == 1) {
            n0 n0Var = this.f189138e;
            ga gaVarV = n0Var.v();
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVarV.f188966p;
            kotlin.jvm.internal.o.e(w3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
            d74.d dVar = (d74.d) w3Var;
            gaVarV.f188965o.setVisibility(8);
            dVar.a(i16 * 1000, false);
            n0Var.f189142g.e9(false);
            n0Var.f189142g.k9();
            if (dVar.isPlaying()) {
                dVar.pause();
                w9 w9Var = this.f189139f;
                w9Var.L(gaVarV, false);
                kotlinx.coroutines.q2 q2Var = w9Var.f189492o;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
            }
        }
    }
}
