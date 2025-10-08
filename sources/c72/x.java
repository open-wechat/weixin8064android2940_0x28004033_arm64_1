package c72;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.plugin.ua;
import com.tencent.mm.plugin.finder.live.view.FinderDisallowInterceptRelativeLayout;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import qb2.nc;
import s65.q5;
import tw4.u7;
import wq4.c52;
import wq4.d52;
import wq4.qe0;
import wq4.ux3;
import wq4.v61;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class x extends d72.b implements h72.c {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public boolean F;
    public ValueAnimator G;

    /* renamed from: m */
    public final String f20174m;

    /* renamed from: n */
    public final oh5.g f20175n;

    /* renamed from: o */
    public final oh5.g f20176o;

    /* renamed from: p */
    public final oh5.g f20177p;

    /* renamed from: q */
    public qe0 f20178q;

    /* renamed from: r */
    public ux3 f20179r;

    /* renamed from: s */
    public boolean f20180s;

    /* renamed from: t */
    public boolean f20181t;

    /* renamed from: u */
    public r2 f20182u;

    /* renamed from: v */
    public boolean f20183v;

    /* renamed from: w */
    public ViewGroup f20184w;

    /* renamed from: x */
    public final oh5.g f20185x;

    /* renamed from: y */
    public final oh5.g f20186y;

    /* renamed from: z */
    public final oh5.g f20187z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f20174m = "LiveAnchorStickerController";
        this.f20175n = oh5.h.a(t.f20159d);
        this.f20176o = oh5.h.a(e.f20042d);
        oh5.g gVarA = oh5.h.a(l.f20090d);
        this.f20177p = oh5.h.a(k.f20086d);
        this.f20182u = new r2(new Point(0, 0), new Size((int) ((Number) ((oh5.n) gVarA).getValue()).floatValue(), (int) W3()));
        this.f20185x = oh5.h.a(new h(this));
        this.f20186y = oh5.h.a(new a(this));
        this.f20187z = oh5.h.a(new v(this));
        this.A = oh5.h.a(new b(this));
        this.B = oh5.h.a(new j(this));
        this.C = oh5.h.a(new u(this));
        this.D = oh5.h.a(new w(this));
        this.E = oh5.h.a(new r(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(c72.x r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof c72.m
            if (r0 == 0) goto L16
            r0 = r10
            c72.m r0 = (c72.m) r0
            int r1 = r0.f20106h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f20106h = r1
            goto L1b
        L16:
            c72.m r0 = new c72.m
            r0.<init>(r8, r10)
        L1b:
            r4 = r0
            java.lang.Object r10 = r4.f20104f
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f20106h
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L4b
            if (r1 == r3) goto L3e
            if (r1 != r2) goto L36
            java.lang.Object r8 = r4.f20103e
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r4.f20102d
            c72.x r9 = (c72.x) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L79
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            java.lang.Object r8 = r4.f20103e
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r4.f20102d
            c72.x r8 = (c72.x) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5f
        L4b:
            kotlin.ResultKt.throwOnFailure(r10)
            c72.y0 r10 = r8.U3()
            r4.f20102d = r8
            r4.f20103e = r9
            r4.f20106h = r3
            java.lang.Object r10 = r10.d(r9, r4)
            if (r10 != r0) goto L5f
            goto L87
        L5f:
            c72.y0 r1 = r8.U3()
            wq4.ux3 r10 = r8.f20179r
            r3 = 0
            r5 = 2
            r6 = 0
            r4.f20102d = r8
            r4.f20103e = r9
            r4.f20106h = r2
            r2 = r10
            java.lang.Object r10 = c72.y0.b(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L76
            goto L87
        L76:
            r7 = r9
            r9 = r8
            r8 = r7
        L79:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            if (r10 == 0) goto L85
            c72.n r0 = new c72.n
            r0.<init>(r9, r8, r10)
            zs4.b.g(r0)
        L85:
            oh5.f0 r0 = oh5.f0.f319900a
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.x.N3(c72.x, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        int size = micInfoData.f296809b.size();
        String str = this.f20174m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onMicInfoChanged size:" + size, null);
        boolean z16 = size > 1;
        if (z16 != this.f20181t) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "set linkMic from " + this.f20181t + " to " + z16, null);
        }
        this.f20181t = z16;
    }

    public final void O3(String source, String initTextContent) {
        LinkedList linkedList;
        LinkedList linkedList2;
        ve0 ve0Var;
        LinkedList linkedList3;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(initTextContent, "initTextContent");
        if (this.f20178q == null) {
            i4(source.concat(" buildDefaultStickerTextItem"), new qe0());
        }
        qe0 qe0Var = this.f20178q;
        ve0 ve0Var2 = null;
        LinkedList linkedList4 = qe0Var != null ? qe0Var.f408220d : null;
        if (linkedList4 == null || linkedList4.isEmpty()) {
            qe0 qe0Var2 = this.f20178q;
            if ((qe0Var2 != null ? qe0Var2.f408220d : null) == null && qe0Var2 != null) {
                qe0Var2.f408220d = new LinkedList();
            }
            qe0 qe0Var3 = this.f20178q;
            if (qe0Var3 != null && (linkedList3 = qe0Var3.f408220d) != null) {
                ve0 ve0Var3 = new ve0();
                ve0Var3.f412432d = ((h62.g) business(h62.g.class)).f259263m;
                ve0Var3.f412433e = ((h62.g) business(h62.g.class)).f259264n;
                ve0Var3.f412437i = 1.0f;
                Bitmap bitmap = V3().f20005g;
                if (bitmap != null) {
                    ve0Var3.f412440o = bitmap.getWidth();
                    ve0Var3.f412441p = bitmap.getHeight();
                }
                ((h62.g) business(h62.g.class)).getClass();
                linkedList3.add(ve0Var3);
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, source + " buildDefaultStickerTextItem new instance EditorTextItemRestoreData," + h62.g.f259258u.b(this.f20178q) + '!', null);
        }
        qe0 qe0Var4 = this.f20178q;
        String str = (qe0Var4 == null || (linkedList2 = qe0Var4.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList2)) == null) ? null : ve0Var.f412439n;
        if (str == null || str.length() == 0) {
            if (initTextContent.length() > 0) {
                qe0 qe0Var5 = this.f20178q;
                if (qe0Var5 != null && (linkedList = qe0Var5.f408220d) != null) {
                    ve0Var2 = (ve0) ph5.n0.X(linkedList);
                }
                if (ve0Var2 == null) {
                    return;
                }
                ve0Var2.f412439n = initTextContent;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.e16 P3(int r13, int r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.x.P3(int, int, java.lang.String):wq4.e16");
    }

    public final void Q3(boolean z16) {
        s9 s9Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "enablePreviewScale " + z16, null);
        kc kcVar = this.f208501e;
        if (kcVar == null || (s9Var = (s9) kcVar.getPlugin(s9.class)) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "setCameraOptionEnable " + z16, null);
        s9Var.f108232r.setCameraOptionEnable(z16);
    }

    public final void R3(boolean z16) {
        th0.q liveCore;
        if (z16 != this.f20180s) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "set enableStickerToScreen from " + this.f20180s + " to " + z16, null);
        }
        this.f20180s = z16;
        kc kcVar = this.f208501e;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) kcVar : null;
        if (t1Var == null || (liveCore = t1Var.getLiveCore()) == null) {
            return;
        }
        ri0.j0 j0Var = liveCore.f221499r;
        j0Var.getClass();
        j0Var.t(new ri0.o(j0Var, z16));
    }

    public final r2 S3() {
        s9 s9Var;
        kc kcVar = this.f208501e;
        ViewGroup viewGroup = (kcVar == null || (s9Var = (s9) kcVar.getPlugin(s9.class)) == null) ? null : s9Var.f3734d;
        int[] iArr = new int[2];
        if (viewGroup != null) {
            viewGroup.getLocationOnScreen(iArr);
        }
        r2 r2Var = new r2(new Point(iArr[0], iArr[1]), new Size(viewGroup != null ? viewGroup.getWidth() : 0, viewGroup != null ? viewGroup.getHeight() : 0));
        this.f20182u = r2Var;
        return r2Var;
    }

    public final h0 T3() {
        return (h0) ((oh5.n) this.f20186y).getValue();
    }

    public final y0 U3() {
        return (y0) ((oh5.n) this.A).getValue();
    }

    public final b2 V3() {
        return (b2) ((oh5.n) this.f20185x).getValue();
    }

    public final float W3() {
        return ((Number) this.f20177p.getValue()).floatValue();
    }

    public final e1 X3() {
        return (e1) ((oh5.n) this.C).getValue();
    }

    public final l2 Y3() {
        return (l2) ((oh5.n) this.f20187z).getValue();
    }

    public final void a4(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, source.concat(" hideStickerEdit!"), null);
        R3(true);
        j4(false);
        h4();
        g4();
    }

    public final void b4(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, source.concat(" hideStickerOperation!"), null);
        R3(true);
        j4(false);
        h4();
        g4();
    }

    public final void c4(String source) {
        qe0 qe0Var;
        kotlin.jvm.internal.o.g(source, "source");
        h62.g gVar = (h62.g) business(h62.g.class);
        qe0 qe0Var2 = gVar.f259260g;
        if (qe0Var2 != null) {
            qe0Var = new qe0();
            byte[] byteArray = qe0Var2.toByteArray();
            if (byteArray != null) {
                try {
                    qe0Var.parseFrom(byteArray);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
        } else {
            qe0Var = null;
        }
        StringBuilder sb6 = new StringBuilder("cloneRestoreData stickerRestoreData:");
        qe0 qe0Var3 = gVar.f259260g;
        sb6.append(qe0Var3 != null ? qe0Var3.hashCode() : 0);
        sb6.append(",cloneRestoreData:");
        sb6.append(qe0Var != null ? qe0Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorStickerSlice", sb6.toString(), null);
        i4(source, qe0Var);
    }

    public final void d4(LinkedList linkedList, float f16, float f17) {
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f16, f17).setDuration(300L);
        duration.addListener(new c(this, f16, f17));
        duration.addUpdateListener(new d(linkedList));
        duration.setInterpolator(new DecelerateInterpolator());
        this.G = duration;
        duration.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e4(java.lang.String r24, android.graphics.Bitmap r25, boolean r26, wq4.qe0 r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.x.e4(java.lang.String, android.graphics.Bitmap, boolean, wq4.qe0, boolean):void");
    }

    public final Boolean f4() {
        if (this.f20184w != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "prepareContainer but have init!", null);
            return Boolean.TRUE;
        }
        MMActivity mMActivityA3 = A3();
        kc kcVar = this.f208501e;
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) kcVar : null;
        if (mMActivityA3 == null || t1Var == null) {
            return null;
        }
        FinderDisallowInterceptRelativeLayout finderDisallowInterceptRelativeLayout = new FinderDisallowInterceptRelativeLayout(mMActivityA3, null);
        finderDisallowInterceptRelativeLayout.setOnClickListener(new i(this));
        t1Var.addView(finderDisallowInterceptRelativeLayout, new ViewGroup.LayoutParams(-1, -1));
        this.f20184w = finderDisallowInterceptRelativeLayout;
        return Boolean.TRUE;
    }

    public final void g4() {
        this.f20183v = false;
        h0 h0VarT3 = T3();
        e80.a1 a1Var = h0VarT3.f20065c;
        if (a1Var != null) {
            StickerEditorContainer stickerEditorContainer = (StickerEditorContainer) a1Var;
            q5 q5Var = stickerEditorContainer.f147123f;
            qq4.q presenter = q5Var != null ? q5Var.getPresenter() : null;
            if (presenter != null) {
                ((qq4.n) presenter).f339144p = null;
            }
            stickerEditorContainer.f147124g = null;
        }
        h0VarT3.f20066d = null;
        y0 y0VarU3 = U3();
        z3 z3Var = y0VarU3.f20196d;
        if (z3Var != null) {
            z3Var.d();
        }
        z3 z3Var2 = y0VarU3.f20196d;
        if (z3Var2 != null) {
            z3Var2.f197543b = null;
        }
        y0VarU3.f20196d = null;
        y0VarU3.c(y0VarU3.f20198f);
        y0VarU3.f20197e = null;
        y0VarU3.f20198f = null;
        y0VarU3.f20199g = null;
        y0VarU3.f20200h = null;
        y0VarU3.f20201i = null;
        StringBuilder sb6 = new StringBuilder("launchMaasReleaseJob maasReleaseJob is activate:");
        kotlinx.coroutines.q2 q2Var = y0VarU3.f20203k;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(y0VarU3.f20194b, sb6.toString(), null);
        kotlinx.coroutines.q2 q2Var2 = y0VarU3.f20203k;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        y0VarU3.f20203k = ld2.u.d(y0VarU3.f20193a, null, null, new n0(y0VarU3, null), 3, null);
        ViewGroup viewGroup = this.f20184w;
        if (viewGroup != null) {
            k4.f304092a.Q2(viewGroup);
        }
        ViewGroup viewGroup2 = this.f20184w;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        this.f20184w = null;
        b2 b2VarV3 = V3();
        View view = b2VarV3.f20007i;
        if (view != null) {
            k4.f304092a.Q2(view);
        }
        b2VarV3.f20007i = null;
        l2 l2VarY3 = Y3();
        View view2 = l2VarY3.f20099c;
        if (view2 != null) {
            k4.f304092a.Q2(view2);
        }
        l2VarY3.f20099c = null;
        LiveBottomSheetPanel liveBottomSheetPanel = l2VarY3.f20100d;
        if (liveBottomSheetPanel != null) {
            liveBottomSheetPanel.setOnVisibilityListener(null);
        }
        ((q2) ((oh5.n) this.D).getValue()).getClass();
    }

    public final void h4() {
        s9 s9Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "resumePreviewScaleState", null);
        kc kcVar = this.f208501e;
        if (kcVar == null || (s9Var = (s9) kcVar.getPlugin(s9.class)) == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("resumeCameraOptionState ");
        sb6.append(s9Var.f108236v == 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", sb6.toString(), null);
        s9Var.f108232r.setCameraOptionEnable(s9Var.f108236v == 1);
    }

    public final void i4(String source, qe0 qe0Var) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f20178q = qe0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, source + " saveTmpRestoreData " + h62.g.f259258u.b(qe0Var), null);
    }

    public final void j4(boolean z16) {
        LinkedList linkedList;
        LinkedList linkedList2;
        if (z16 != this.F) {
            boolean zP4 = ((zd2.v0) business(zd2.v0.class)).P4();
            com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "modify editing from " + this.F + " to " + z16 + ",is beforeLive:" + zP4 + ", liveState:" + ((zd2.v0) business(zd2.v0.class)).X1, null);
            if (z16) {
                kc kcVar = this.f208501e;
                if (kcVar != null) {
                    kcVar.onPluginAlphaModify(1.0f, 0.3f);
                }
            } else {
                kc kcVar2 = this.f208501e;
                if (kcVar2 != null) {
                    kcVar2.onPluginAlphaModify(0.3f, 1.0f);
                }
            }
            if (zP4) {
                if (z16) {
                    ua uaVar = (ua) E3(ua.class);
                    if (uaVar != null) {
                        linkedList2 = new LinkedList();
                        linkedList2.add(uaVar);
                    } else {
                        linkedList2 = null;
                    }
                    d4(linkedList2, 1.0f, 0.3f);
                } else {
                    ua uaVar2 = (ua) E3(ua.class);
                    if (uaVar2 != null) {
                        linkedList = new LinkedList();
                        linkedList.add(uaVar2);
                    } else {
                        linkedList = null;
                    }
                    d4(linkedList, 0.3f, 1.0f);
                }
            }
        }
        if (!z16) {
            p1 p1Var = (p1) ((oh5.n) this.E).getValue();
            com.tencent.mm.sdk.platformtools.m2.j(p1Var.f20130b, "runDropTask size:" + p1Var.a().size(), null);
            if (!p1Var.a().isEmpty()) {
                synchronized (p1Var.a()) {
                    Iterator it = p1Var.a().iterator();
                    kotlin.jvm.internal.o.f(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next = it.next();
                        kotlin.jvm.internal.o.f(next, "next(...)");
                        ((Runnable) next).run();
                        it.remove();
                    }
                }
            }
        }
        this.F = z16;
    }

    public final void k4(ux3 ux3Var) {
        StringBuilder sb6 = new StringBuilder("set selectTextSticker:");
        sb6.append(ux3Var != null ? h62.g.f259258u.d(ux3Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, sb6.toString(), null);
        this.f20179r = ux3Var;
    }

    public final void l4(int i16, String pictureFilePath) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(pictureFilePath, "pictureFilePath");
        boolean z16 = i16 == 2 || i16 == 1;
        String str = this.f20174m;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "showStickerEdit fail,stickerType:" + i16 + " invalid!", null);
            return;
        }
        if (this.f20181t) {
            u7.m(B3(), B3().getResources().getString(R.string.lju));
            com.tencent.mm.sdk.platformtools.m2.j(str, "showStickerEdit is linking!", null);
        } else if (!kotlin.jvm.internal.o.b(f4(), Boolean.TRUE)) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "showStickerEdit fail,sticker edit container is null!", null);
            a4("showStickerEdit fail");
        } else {
            if (i16 == 1) {
                ld2.u.p(this, null, null, new q(this, i16, pictureFilePath, null), 3, null);
            } else {
                T3().b(i16, 1, pictureFilePath);
            }
            j4(true);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "startPolling", null);
        nc.f334695h.e(18, new c52(), new s(this, d52.class), false);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "stopPolling", null);
        nc.f334695h.f(18);
        T3().a();
        Bitmap bitmap = V3().f20005g;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ((p1) ((oh5.n) this.E).getValue()).a().clear();
        y0 y0VarU3 = U3();
        kotlinx.coroutines.q2 q2Var = y0VarU3.f20203k;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        l0 l0Var = y0VarU3.f20202j;
        if (l0Var != null) {
            l0Var.a("onLiveDeactivate");
        }
        y0VarU3.f20202j = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        oh5.f0 f0Var;
        e1 e1VarX3 = X3();
        x xVar = e1VarX3.f20044a;
        qe0 qe0Var = ((h62.g) xVar.business(h62.g.class)).f259260g;
        if (qe0Var != null) {
            if ((e1VarX3.f20047d.length() > 0) && kotlin.jvm.internal.o.b(e1VarX3.f20047d, z2.a(ah0.b0.g(qe0Var).toString()))) {
                String str = "upload StickTask When LiveStart:" + e1VarX3.f20047d + '!';
                String str2 = e1VarX3.f20045b;
                com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
                e1VarX3.f20047d = "";
                MMActivity mMActivityA3 = xVar.A3();
                if (mMActivityA3 != null) {
                    e1VarX3.b("before:", mMActivityA3, qe0Var);
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(str2, "upload StickTask When LiveStart but activity is null!", null);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        y0 y0VarU3 = U3();
        ld2.u.p(y0VarU3.f20193a, null, null, new q0(y0VarU3, null), 3, null);
        p1 p1Var = (p1) ((oh5.n) this.E).getValue();
        ld2.u.p(p1Var.f20129a, null, null, new o1(p1Var, null), 3, null);
        q2 q2Var = (q2) ((oh5.n) this.D).getValue();
        if (((h62.g) q2Var.f20141a.business(h62.g.class)).G3()) {
            q2Var.d();
            q2Var.a();
        }
        ld2.u.p(this, null, null, new g(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        com.tencent.mm.sdk.platformtools.m2.j(this.f20174m, "onViewUnmount", null);
        a4("onViewUnmount");
    }
}
