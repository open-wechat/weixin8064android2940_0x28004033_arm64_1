package com.tencent.mm.ui.chatting.gallery;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBar;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes3.dex */
public final class w9 extends m0 {
    public static final d8 M = new d8(null);
    public long A;
    public wy4.p B;
    public final ya C;
    public boolean D;
    public e8 E;
    public boolean F;
    public final oq3.e G;
    public int H;
    public long I;

    /* renamed from: J */
    public long f189489J;
    public int K;
    public int L;

    /* renamed from: m */
    public kotlinx.coroutines.x0 f189490m;

    /* renamed from: n */
    public ho4.j0 f189491n;

    /* renamed from: o */
    public kotlinx.coroutines.q2 f189492o;

    /* renamed from: p */
    public kotlinx.coroutines.q2 f189493p;

    /* renamed from: q */
    public long f189494q;

    /* renamed from: r */
    public boolean f189495r;

    /* renamed from: s */
    public String f189496s;

    /* renamed from: t */
    public final HashMap f189497t;

    /* renamed from: u */
    public boolean f189498u;

    /* renamed from: v */
    public t64.u f189499v;

    /* renamed from: w */
    public hb0.s0 f189500w;

    /* renamed from: x */
    public long f189501x;

    /* renamed from: y */
    public long f189502y;

    /* renamed from: z */
    public long f189503z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(n0 adapter) {
        super(adapter);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f189490m = kotlinx.coroutines.y0.b();
        this.f189497t = new HashMap();
        this.C = new ya();
        this.E = e8.f188890h;
        this.G = new m9(adapter, this);
    }

    public static final t64.u A(w9 w9Var, com.tencent.mm.storage.i8 i8Var, aw0.t2 t2Var, c74.c cVar, TPVideoPlayReportStruct tPVideoPlayReportStruct) {
        w9Var.getClass();
        o oVar = o.f189202a;
        t64.k kVar = (t64.k) o.f189203b.get(Long.valueOf(i8Var.getMsgId()));
        if (kVar != null) {
            return kVar;
        }
        t64.k kVar2 = new t64.k(new p(i8Var, t2Var, cVar, new p8(tPVideoPlayReportStruct, t2Var)));
        w9Var.f189499v = kVar2;
        return kVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B(com.tencent.mm.ui.chatting.gallery.w9 r10, com.tencent.mm.storage.i8 r11, int r12, com.tencent.mm.ui.chatting.gallery.ga r13, kotlin.coroutines.Continuation r14) {
        /*
            r10.getClass()
            boolean r0 = r14 instanceof com.tencent.mm.ui.chatting.gallery.q8
            if (r0 == 0) goto L16
            r0 = r14
            com.tencent.mm.ui.chatting.gallery.q8 r0 = (com.tencent.mm.ui.chatting.gallery.q8) r0
            int r1 = r0.f189275f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f189275f = r1
            goto L1b
        L16:
            com.tencent.mm.ui.chatting.gallery.q8 r0 = new com.tencent.mm.ui.chatting.gallery.q8
            r0.<init>(r10, r14)
        L1b:
            java.lang.Object r14 = r0.f189273d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f189275f
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r14)
            goto L63
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L32:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Class<tt.x> r14 = tt.x.class
            bv4.m r14 = bv4.n0.c(r14)
            tt.x r14 = (tt.x) r14
            com.tencent.mm.plugin.backup.roambackup.o1 r14 = (com.tencent.mm.plugin.backup.roambackup.o1) r14
            boolean r14 = r14.sa()
            if (r14 != 0) goto L48
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L6d
        L48:
            r14 = 50
            r10.K(r13, r14)
            kotlinx.coroutines.o0 r14 = kotlinx.coroutines.p1.f293216c
            com.tencent.mm.ui.chatting.gallery.s8 r2 = new com.tencent.mm.ui.chatting.gallery.s8
            r9 = 0
            r4 = r2
            r5 = r11
            r6 = r10
            r7 = r13
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f189275f = r3
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r2, r0)
            if (r14 != r1) goto L63
            goto L6d
        L63:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r10 = r14.booleanValue()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r10)
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w9.B(com.tencent.mm.ui.chatting.gallery.w9, com.tencent.mm.storage.i8, int, com.tencent.mm.ui.chatting.gallery.ga, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void C(w9 w9Var, ga gaVar) {
        if (w9Var.f188867d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoDownloadComplete", null);
        if (gaVar.f188953c == w9Var.f188867d.f189142g.A7()) {
            w9Var.f188867d.f189142g.H8(gaVar.f188953c);
        }
    }

    public static final void D(w9 w9Var, ga gaVar) {
        ImageGalleryUI imageGalleryUI;
        ImageGalleryUI imageGalleryUI2;
        View view;
        if (w9Var.f188867d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoPlaying", null);
        gaVar.g(true, 1.0f);
        gaVar.d();
        gaVar.f188975y.setVisibility(8);
        w9Var.f188867d.f189142g.V8(false);
        if (w9Var.f188867d.f189142g.m8()) {
            w9Var.f188867d.f189142g.getClass();
        }
        if (M.a() && (view = (imageGalleryUI2 = w9Var.f188867d.f189142g).L1) != null) {
            view.setContentDescription(imageGalleryUI2.getString(R.string.x5));
        }
        gaVar.d();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVar.f188966p;
        kotlin.jvm.internal.o.e(w3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
        d74.d dVar = (d74.d) w3Var;
        ho4.j0 j0Var = w9Var.f189491n;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        if (dVar.getF164616z()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoPlaying: mute play, no need to request focus", null);
        } else {
            ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.i.f263799c, new a9(dVar));
            w9Var.f189491n = j0VarIg;
            dVar.setMute(!(j0VarIg != null && ((io4.e) j0VarIg).f271784c));
        }
        ImageGalleryUI imageGalleryUI3 = w9Var.f188867d.f189142g;
        imageGalleryUI3.L7();
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar = imageGalleryUI3.D1;
        redesignVideoPlayerSeekBar.setVideoTotalTime(dVar.getDuration() / 1000);
        redesignVideoPlayerSeekBar.a(dVar.getCurrentPosition() / 1000);
        kotlinx.coroutines.q2 q2Var = w9Var.f189492o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        w9Var.f189492o = kotlinx.coroutines.l.d(w9Var.f189490m, null, null, new v8(dVar, redesignVideoPlayerSeekBar, w9Var, null), 3, null);
        kotlinx.coroutines.q2 q2Var2 = w9Var.f189493p;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        w9Var.f189493p = kotlinx.coroutines.l.d(w9Var.f189490m, null, null, new o9(w9Var, dVar, null), 3, null);
        if (w9Var.f188867d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "keep screen on", null);
            w9Var.f188867d.f189142g.getContext().getWindow().addFlags(128);
        }
        n0 n0Var = w9Var.f188867d;
        if (n0Var != null && (imageGalleryUI = n0Var.f189142g) != null) {
            com.tencent.mm.storage.i8 i8VarW = n0Var.w();
            o2 o2Var = imageGalleryUI.f188711z;
            o2Var.getClass();
            if (i8VarW != null && i8VarW.P2() && o2Var.f175781i != 2) {
                o2Var.c(i8VarW, o2Var.a());
                o2Var.f175781i = 2;
            }
        }
        if (w9Var.E == e8.f188888f) {
            ImageGalleryUI imageGalleryUI4 = w9Var.f188867d.f189142g;
            imageGalleryUI4.b9(false, imageGalleryUI4.A7());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object E(com.tencent.mm.ui.chatting.gallery.w9 r6, t64.u r7, com.tencent.mm.storage.i8 r8, aw0.t2 r9, d74.d r10, com.tencent.mm.ui.chatting.gallery.ga r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w9.E(com.tencent.mm.ui.chatting.gallery.w9, t64.u, com.tencent.mm.storage.i8, aw0.t2, d74.d, com.tencent.mm.ui.chatting.gallery.ga, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object F(com.tencent.mm.ui.chatting.gallery.w9 r9, t64.u r10, com.tencent.mm.storage.i8 r11, aw0.t2 r12, d74.d r13, com.tencent.mm.ui.chatting.gallery.ga r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w9.F(com.tencent.mm.ui.chatting.gallery.w9, t64.u, com.tencent.mm.storage.i8, aw0.t2, d74.d, com.tencent.mm.ui.chatting.gallery.ga, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean I() {
        return M.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G(com.tencent.mm.storage.i8 r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w9.G(com.tencent.mm.storage.i8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean H(f8 f8Var) {
        if (f8Var == null) {
            return false;
        }
        int iA7 = this.f188867d.f189142g.A7();
        int i16 = f8Var.f188912a;
        if (iA7 != i16) {
            this.f188867d.f189148p.k(i16);
            return false;
        }
        ga gaVarJ = j(i16);
        if (gaVarJ != null) {
            gaVarJ.d();
            gaVarJ.f188975y.setVisibility(8);
            gaVarJ.d();
            gaVarJ.f188967q.setVisibility(8);
            gaVarJ.d();
            gaVarJ.f188965o.setVisibility(8);
        }
        this.F = true;
        this.f188867d.f189142g.e9(false);
        return true;
    }

    public final void J(ga gaVar) {
        if (this.f188867d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoBuffering", null);
        gaVar.d();
        gaVar.f188965o.setVisibility(8);
        gaVar.d();
        gaVar.f188967q.setVisibility(8);
        gaVar.d();
        gaVar.f188975y.setVisibility(0);
        this.f188867d.f189142g.k9();
        kotlinx.coroutines.q2 q2Var = this.f189493p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f189493p = null;
    }

    public final void K(ga gaVar, int i16) {
        if (this.f188867d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoDownloading: " + i16, null);
        gaVar.d();
        gaVar.f188965o.setVisibility(8);
        gaVar.d();
        gaVar.f188975y.setVisibility(8);
        gaVar.d();
        gaVar.f188967q.setProgress(i16);
        if (!P()) {
            gaVar.d();
            gaVar.f188967q.setVisibility(0);
            return;
        }
        if (gaVar.f188953c == this.f188867d.f189142g.A7()) {
            ImageGalleryUI imageGalleryUI = this.f188867d.f189142g;
            gaVar.d();
            int progress = gaVar.f188967q.getProgress();
            if (imageGalleryUI.A7() == gaVar.f188953c) {
                t2 t2Var = imageGalleryUI.Y2;
                if (t2Var != null) {
                    t2.b(t2Var, new ImageGalleryUI$$x(), Integer.valueOf(progress));
                } else if (imageGalleryUI.D7(imageGalleryUI.f188641h.w().getMsgId()) == 2 || imageGalleryUI.D7(imageGalleryUI.f188641h.w().getMsgId()) == 1) {
                    imageGalleryUI.F7();
                    imageGalleryUI.f188702x0.b(progress);
                }
            }
        }
    }

    public final void L(ga gaVar, boolean z16) {
        ImageGalleryUI imageGalleryUI;
        int i16;
        if (this.f188867d == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onVideoStopped(" + gaVar.f188953c + ')', null);
        if (M.a()) {
            ImageGalleryUI imageGalleryUI2 = this.f188867d.f189142g;
            View view = imageGalleryUI2.L1;
            if (view != null) {
                view.setContentDescription(imageGalleryUI2.getString(R.string.xf));
            }
        } else {
            this.f188867d.f189142g.k9();
        }
        if (z16) {
            this.f188867d.f189142g.V8(true);
            gaVar.d();
            gaVar.f188967q.setVisibility(8);
            gaVar.d();
            gaVar.f188975y.setVisibility(8);
            gaVar.d();
            gaVar.f(gaVar.f188965o, 0);
            ((gb0.c) bv4.n0.c(gb0.c.class)).getClass();
            gaVar.d();
            gaVar.f(gaVar.f188965o, 8);
        }
        ho4.j0 j0Var = this.f189491n;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f189491n = null;
        if (this.f188867d != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "release screen on", null);
            this.f188867d.f189142g.getContext().getWindow().clearFlags(128);
        }
        kotlinx.coroutines.q2 q2Var = this.f189492o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f189492o = null;
        kotlinx.coroutines.q2 q2Var2 = this.f189493p;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        this.f189493p = null;
        n0 n0Var = this.f188867d;
        if (n0Var != null && (imageGalleryUI = n0Var.f189142g) != null) {
            com.tencent.mm.storage.i8 i8VarW = n0Var.w();
            o2 o2Var = imageGalleryUI.f188711z;
            o2Var.getClass();
            if (i8VarW != null && i8VarW.P2() && (i16 = o2Var.f175781i) != 4) {
                if (i16 != 3) {
                    o2Var.c(i8VarW, 8);
                }
                o2Var.f175781i = 3;
            }
        }
        wy4.p pVar = this.f189110e;
        if (pVar != null) {
            pVar.f418202g.f58683m = fi5.d.c((System.currentTimeMillis() - pVar.f418200e) / 1000.0f);
        }
        wy4.p pVar2 = this.f189110e;
        if (pVar2 != null) {
            pVar2.a();
        }
        this.f189110e = null;
    }

    public final void M(com.tencent.mm.storage.i8 i8Var, int i16) {
        this.D = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "play thumb video(msgid=" + i8Var.getMsgId() + "),not playRawVideo", null);
        ga gaVarJ = j(i16);
        if (gaVarJ == null) {
            return;
        }
        gaVarJ.d();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVarJ.f188966p;
        ThumbPlayerViewContainer thumbPlayerViewContainer = w3Var instanceof ThumbPlayerViewContainer ? (ThumbPlayerViewContainer) w3Var : null;
        if (thumbPlayerViewContainer != null) {
            thumbPlayerViewContainer.i();
        }
        gaVarJ.d();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var2 = gaVarJ.f188966p;
        kotlin.jvm.internal.o.e(w3Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
        kotlinx.coroutines.l.d(this.f189490m, null, null, new h9(this, gaVarJ, i8Var, (d74.d) w3Var2, null), 3, null);
    }

    public final void N(d74.d dVar) {
        RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar;
        ImageGalleryUI imageGalleryUI;
        if (M.a()) {
            n0 n0Var = this.f188867d;
            if (n0Var == null || (imageGalleryUI = n0Var.f189142g) == null) {
                redesignVideoPlayerSeekBar = null;
            } else {
                imageGalleryUI.L7();
                redesignVideoPlayerSeekBar = imageGalleryUI.D1;
            }
            if (redesignVideoPlayerSeekBar instanceof RedesignVideoPlayerSeekBarWithAnimation) {
                ImageGalleryUI imageGalleryUI2 = this.f188867d.f189142g;
                imageGalleryUI2.L7();
                RedesignVideoPlayerSeekBar redesignVideoPlayerSeekBar2 = imageGalleryUI2.D1;
                kotlin.jvm.internal.o.e(redesignVideoPlayerSeekBar2, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation");
                RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation = (RedesignVideoPlayerSeekBarWithAnimation) redesignVideoPlayerSeekBar2;
                if (dVar != null) {
                    float f16 = dVar.getF();
                    float f17 = 1.0f;
                    if (f16 == 1.0f) {
                        f17 = 1.5f;
                    } else {
                        if (f16 == 1.5f) {
                            f17 = 2.0f;
                        }
                    }
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(redesignVideoPlayerSeekBarWithAnimation.getSpeedRatioTextView(), ph5.c1.j(new oh5.l("before_speed_select", Float.valueOf(f16)), new oh5.l("speed_select", Float.valueOf(f17))));
                }
                redesignVideoPlayerSeekBarWithAnimation.setOnVideoSpeedChangeListener(new n9(this, redesignVideoPlayerSeekBarWithAnimation));
            }
        }
    }

    public final void O(boolean z16) {
        if (!P() || !this.f189498u || z16) {
            this.f189498u = false;
            t64.u uVar = this.f189499v;
            if (uVar != null) {
                ((t64.k) uVar).p();
                return;
            }
            return;
        }
        t64.u uVar2 = this.f189499v;
        if (uVar2 != null) {
            o oVar = o.f189202a;
            long j16 = ((t64.k) uVar2).f361801w;
            t64.k kVar = (t64.k) uVar2;
            ReentrantReadWriteLock reentrantReadWriteLock = o.f189204c;
            reentrantReadWriteLock.writeLock().lock();
            try {
                o.f189203b.put(Long.valueOf(j16), kVar);
                kVar.f361800v = n.f189141d;
                reentrantReadWriteLock.writeLock().unlock();
                o.f189205d.put(Long.valueOf(j16), Boolean.TRUE);
                t64.u uVar3 = this.f189499v;
                if (uVar3 != null) {
                    ((t64.k) uVar3).m();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "keep thumb video download [" + j16 + ']', null);
            } catch (Throwable th6) {
                reentrantReadWriteLock.writeLock().unlock();
                throw th6;
            }
        }
        this.f189499v = null;
        this.f189498u = false;
    }

    public final boolean P() {
        return ((gb0.c1) ((dp4.o) bv4.n0.c(dp4.o.class))).aa() && this.E == e8.f188886d;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.e
    public boolean h(ga holder, com.tencent.mm.storage.i8 i8Var, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.h(holder, i8Var, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "filling: " + i16, null);
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video.tp", "null msg: imgPath=null", null);
            return false;
        }
        HashMap map = this.f189497t;
        if (!map.containsKey(i8Var.I0())) {
            map.put(i8Var.I0(), new f8(i16, i8Var, null, 4, null));
        }
        if (!kotlinx.coroutines.y0.h(this.f189490m)) {
            this.f189490m = kotlinx.coroutines.y0.b();
        }
        holder.d();
        if (!(holder.f188966p instanceof d74.d)) {
            throw new IllegalStateException("Must use ThumbPlayerTextureView".toString());
        }
        holder.d();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = holder.f188966p;
        kotlin.jvm.internal.o.e(w3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
        d74.d dVar = (d74.d) w3Var;
        if (dVar.isPlaying()) {
            dVar.stop();
        }
        dVar.setScaleType(com.tencent.mm.pluginsdk.ui.k1.CONTAIN);
        holder.f188968r.setVisibility(8);
        holder.d();
        holder.f188967q.setVisibility(8);
        holder.d();
        holder.f188975y.setVisibility(8);
        holder.g(false, 0.0f);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f189494q = System.currentTimeMillis();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new u8(i8Var, this, holder, null), 2, null);
        N(dVar);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.e
    public ga j(int i16) {
        ga gaVarJ = super.j(i16);
        if (gaVarJ == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video.tp", "getHolder(" + i16 + ") returns null!", null);
        }
        return gaVarJ;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.m0
    public void m(com.tencent.mm.storage.i8 i8Var) {
        if (this.f189498u) {
            if ((i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "cancelThumbVideoDownload msgId: " + i8Var.getMsgId(), null);
                this.f189498u = false;
                t64.k kVarC = o.f189202a.c(i8Var.getMsgId());
                if (kotlin.jvm.internal.o.b(this.f189499v, kVarC) || kVarC == null) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "force stop cachedDownloader [" + kVarC.f361801w + ']', null);
                kVarC.p();
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.m0
    public void n() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Imagegallery.handler.video.tp", "detach", null);
        hb0.s0 s0Var = this.f189500w;
        if (s0Var != null) {
            ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
            aw0.m2.ya().y(s0Var);
        }
        y();
        this.f188867d = null;
        Set setKeySet = k.f189056b.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        Iterator it = setKeySet.iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            long jLongValue = ((Number) it.next()).longValue();
            HashMap map = k.f189056b;
            t64.k kVar = (t64.k) map.get(Long.valueOf(jLongValue));
            if (kVar != null) {
                kVar.f361790l = null;
            }
            if (kVar != null && kVar.f361784f) {
                z16 = true;
            }
            if (z16) {
                map.remove(Long.valueOf(jLongValue));
                k.f189057c.remove(Long.valueOf(jLongValue));
            }
        }
        o oVar = o.f189202a;
        StringBuilder sb6 = new StringBuilder("clearCallback: clearing callbacks, size=");
        ConcurrentHashMap concurrentHashMap = o.f189203b;
        sb6.append(concurrentHashMap.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.C2CThumbVideoDownloader", sb6.toString(), null);
        Set setKeySet2 = concurrentHashMap.keySet();
        kotlin.jvm.internal.o.f(setKeySet2, "<get-keys>(...)");
        Iterator it5 = setKeySet2.iterator();
        while (it5.hasNext()) {
            long jLongValue2 = ((Number) it5.next()).longValue();
            t64.k kVar2 = (t64.k) o.f189203b.get(Long.valueOf(jLongValue2));
            if (kVar2 != null) {
                kVar2.f361790l = null;
            }
            if (kVar2 != null && kVar2.f361784f) {
                oVar.c(jLongValue2);
                o.f189205d.remove(Long.valueOf(jLongValue2));
            }
        }
        wy4.p pVar = this.f189110e;
        if (pVar != null) {
            pVar.a();
        }
        wy4.p pVar2 = this.f189111f;
        if (pVar2 != null) {
            pVar2.a();
        }
        kotlinx.coroutines.y0.e(this.f189490m, null, 1, null);
        kotlinx.coroutines.y0.e(this.C.f189553a, null, 1, null);
        o oVar2 = o.f189202a;
        o.f189204c.writeLock().lock();
        try {
            Set setKeySet3 = o.f189203b.keySet();
            kotlin.jvm.internal.o.f(setKeySet3, "<get-keys>(...)");
            Iterator it6 = setKeySet3.iterator();
            while (it6.hasNext()) {
                long jLongValue3 = ((Number) it6.next()).longValue();
                ConcurrentHashMap concurrentHashMap2 = o.f189203b;
                t64.k kVar3 = (t64.k) concurrentHashMap2.get(Long.valueOf(jLongValue3));
                if (kVar3 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.C2CThumbVideoDownloader", " try resumeAll: downloader[" + jLongValue3 + "] , finished = {" + kVar3.f361784f + "},downloading is {" + kVar3.i() + '}', null);
                    if (kVar3.f361784f) {
                        oVar2.c(jLongValue3);
                    } else if (!kVar3.i()) {
                        kVar3.f361779a.f(0);
                        if (!kVar3.o()) {
                            concurrentHashMap2.remove(Long.valueOf(jLongValue3));
                        }
                    }
                }
            }
        } finally {
            o.f189204c.writeLock().unlock();
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.m0
    public void v(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "pause()", null);
        ga gaVarJ = j(i16);
        if (gaVarJ == null) {
            return;
        }
        gaVarJ.d();
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVarJ.f188966p;
        kotlin.jvm.internal.o.e(w3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.thumbplayer.view.IThumbPlayerVideoView");
        ((d74.d) w3Var).pause();
        this.f188867d.f189142g.V8(true);
        L(gaVarJ, true);
        if (P() && this.f189498u) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "pause video int downloading video,call requestall", null);
            t64.u uVar = this.f189499v;
            if (uVar != null) {
                ((t64.k) uVar).m();
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.m0
    public void w(ga gaVar, String str) throws Throwable {
        if (gaVar != null) {
            gaVar.d();
            if (this.f188867d != null) {
                gaVar.d();
                gaVar.f188969s.setVisibility(0);
                gaVar.d();
                TextView textView = gaVar.f188970t;
                String string = this.f188867d.f189142g.getString(R.string.k7w);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str == null) {
                    str = string;
                }
                textView.setText(str);
                gaVar.d();
                gaVar.f188964n.setVisibility(0);
                gaVar.d();
                gaVar.f188965o.setVisibility(8);
                x(gaVar);
            }
        }
        if (gaVar != null) {
            gaVar.d();
            gaVar.f(gaVar.f188965o, 8);
        }
    }

    @Override // com.tencent.mm.ui.chatting.gallery.m0
    public void x(ga holder) throws Throwable {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "stop(" + holder.f188953c + ')', null);
        holder.g(false, 0.0f);
        com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = holder.f188966p;
        d74.d dVar = w3Var instanceof d74.d ? (d74.d) w3Var : null;
        if (dVar == null) {
            return;
        }
        holder.d();
        int currentPosition = holder.f188966p.getCurrentPosition();
        if (!this.f189495r) {
            aw0.b3.y(this.f189496s, Math.max(currentPosition - 1000, 0), dVar.getIsOnlineVideo());
        }
        O(false);
        dVar.stop();
        L(holder, true);
    }

    @Override // com.tencent.mm.ui.chatting.gallery.m0
    public void y() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "stopAll", null);
        SparseArray sparseArray = this.f188867d.f367770f;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view = (View) sparseArray.get(sparseArray.keyAt(i16));
            ga gaVar = (ga) (view != null ? view.getTag() : null);
            if ((gaVar != null ? gaVar.f188962l : null) != null) {
                com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = gaVar.f188966p;
                d74.d dVar = w3Var instanceof d74.d ? (d74.d) w3Var : null;
                if (dVar != null && dVar.isInitialized()) {
                    x(gaVar);
                }
            }
        }
        O(false);
        this.f189499v = null;
        this.f189498u = false;
        kotlinx.coroutines.y0.e(this.f189490m, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03ef  */
    @Override // com.tencent.mm.ui.chatting.gallery.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(com.tencent.mm.storage.i8 r19, int r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.w9.z(com.tencent.mm.storage.i8, int):void");
    }
}
