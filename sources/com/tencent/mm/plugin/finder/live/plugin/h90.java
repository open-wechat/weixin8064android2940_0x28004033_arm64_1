package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveStartDragCloseEvent;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.rtmp.TXLivePlayConfig;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class h90 extends i {

    /* renamed from: p */
    public final aj0.c f106847p;

    /* renamed from: q */
    public final String f106848q;

    /* renamed from: r */
    public LiveVideoView f106849r;

    /* renamed from: s */
    public int f106850s;

    /* renamed from: t */
    public final kotlinx.coroutines.q2 f106851t;

    /* renamed from: u */
    public boolean f106852u;

    /* renamed from: v */
    public final FinderLiveTXLivePlayerPlugin$dragCloseEventListener$1 f106853v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.finder.live.plugin.FinderLiveTXLivePlayerPlugin$dragCloseEventListener$1] */
    public h90(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106847p = statusMonitor;
        this.f106848q = "MicroMsg.FinderLiveTXLivePlayerPlugin@" + hashCode();
        this.f106849r = (LiveVideoView) root.findViewById(R.id.ig5);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f106853v = new IListener<FinderLiveStartDragCloseEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveTXLivePlayerPlugin$dragCloseEventListener$1
            {
                this.__eventId = -1361166058;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveStartDragCloseEvent event = (FinderLiveStartDragCloseEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                h90 h90Var = this.f105885d;
                com.tencent.mm.sdk.platformtools.m2.j(h90Var.f106848q, "rcv FinderLiveStartDragCloseEvent", null);
                h90Var.f106849r.setAlpha(0.0f);
                LiveVideoView liveVideoView = h90Var.f106849r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(liveVideoView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(liveVideoView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin$dragCloseEventListener$1", "callback", "(Lcom/tencent/mm/autogen/events/FinderLiveStartDragCloseEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                liveVideoView.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(liveVideoView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin$dragCloseEventListener$1", "callback", "(Lcom/tencent/mm/autogen/events/FinderLiveStartDragCloseEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(liveVideoView, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LiveVideoView liveVideoView2 = h90Var.f106849r;
                liveVideoView2.getClass();
                SurfaceView surfaceView = liveVideoView2.f64624g;
                if (surfaceView != null) {
                    liveVideoView2.removeView(surfaceView);
                }
                liveVideoView2.f64624g = null;
                return false;
            }
        };
        root.setPadding(0, 0, 0, 0);
        this.f106849r.f64622e = null;
        this.f106851t = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new w80(this, null), 3, null);
    }

    public static /* synthetic */ void D1(h90 h90Var, int i16, TXLivePlayConfig tXLivePlayConfig, int i17, boolean z16, boolean z17, di5.l lVar, di5.a aVar, int i18, Object obj) throws Throwable {
        h90Var.C1((i18 & 1) != 0 ? 1 : i16, (i18 & 2) != 0 ? md2.k4.f304092a.g0(h90Var.f106848q) : tXLivePlayConfig, i17, (i18 & 8) != 0 ? false : z16, (i18 & 16) != 0 ? true : z17, (i18 & 32) != 0 ? null : lVar, (i18 & 64) != 0 ? null : aVar);
    }

    public static final Object s1(h90 h90Var, SurfaceView surfaceView, Continuation continuation) {
        h90Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        int width = surfaceView.getWidth();
        int height = surfaceView.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin", "requestPixelCopy", "(Landroid/view/SurfaceView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveTXLivePlayerPlugin", "requestPixelCopy", "(Landroid/view/SurfaceView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        PixelCopy.request(surfaceView, bitmapCreateBitmap, new c90(rVar, bitmapCreateBitmap), new Handler(Looper.getMainLooper()));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static final x80 x1(h90 h90Var, TXLivePlayConfig tXLivePlayConfig, LiveVideoView liveVideoView) {
        xh0.w wVarT0;
        ni0.s sVarV1 = h90Var.v1();
        if (sVarV1 != null) {
            Context context = h90Var.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            wVarT0 = sVarV1.T0(context, tXLivePlayConfig, new b90(), ((zd2.v0) h90Var.P0(zd2.v0.class)).e5());
        } else {
            wVarT0 = null;
        }
        return new x80(wVarT0, liveVideoView);
    }

    public final boolean A1() {
        return ((f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class))).q9();
    }

    public final void B1(boolean z16) {
        ni0.s sVarV1 = v1();
        if (sVarV1 != null) {
            sVarV1.a1(z16);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f106848q, "txLivePlayer, mute:" + z16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:367:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x05af  */
    /* JADX WARN: Type inference failed for: r1v50, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C1(int r30, com.tencent.rtmp.TXLivePlayConfig r31, int r32, boolean r33, boolean r34, di5.l r35, di5.a r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.h90.C1(int, com.tencent.rtmp.TXLivePlayConfig, int, boolean, boolean, di5.l, di5.a):void");
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        RectF rectF;
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        l92.c cVar = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        if (cVar != null) {
            xh0.w wVarY1 = y1();
            yh0.c cVar2 = wVarY1 instanceof yh0.c ? (yh0.c) wVarY1 : null;
            if (cVar2 != null) {
                StringBuilder sb6 = new StringBuilder("getBlendAlphaRect list: ");
                LinkedList linkedList = cVar.f296824h;
                sb6.append(linkedList.size());
                sb6.append(" value: ");
                sb6.append(linkedList);
                String string = sb6.toString();
                String str = this.f106848q;
                com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
                if (linkedList.size() <= 0 || !((zd2.d4) P0(zd2.d4.class)).m4()) {
                    rectF = new RectF(-1.0f, -1.0f, -1.0f, -1.0f);
                } else {
                    Object obj = linkedList.get(0);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    l92.g gVar = (l92.g) obj;
                    float f16 = gVar.f296833c;
                    float f17 = gVar.f296831a;
                    float f18 = gVar.f296834d;
                    float f19 = gVar.f296832b;
                    rectF = new RectF(f17, f19, f16 + f17, f18 + f19);
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "getBlendAlphaRect rect: " + rectF, null);
                yh0.o oVar = ((yh0.i) cVar2.m()).f436889b;
                if (oVar != null) {
                    oVar.J1(rectF);
                }
                RectF[] rectFArrL = qa2.r.f334077a.l(cVar.f296820d, cVar.f296821e, cVar.f296822f, cVar.f296819c, cVar.f296817a);
                StringBuilder sb7 = new StringBuilder("revertAlphaRectList: ");
                sb7.append(rectFArrL != null ? ph5.z.Y(rectFArrL, ", ", null, null, 0, null, null, 62, null) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                yh0.o oVar2 = ((yh0.i) cVar2.m()).f436889b;
                if (oVar2 != null) {
                    oVar2.X8(rectFArrL);
                }
            }
        }
    }

    public final void E1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f106848q, "stopPlay, type:" + this.f106850s, null);
        ni0.s sVarV1 = v1();
        if (sVarV1 != null) {
            sVarV1.O0(z16);
        }
    }

    public final void F1() throws Throwable {
        E1(true);
        md2.k4 k4Var = md2.k4.f304092a;
        D1(this, 0, k4Var.g0(this.f106848q), k4Var.U0(S0(), v0(), false), false, !((zd2.v0) P0(zd2.v0.class)).e5(), null, null, 105, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0096  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r12, android.os.Bundle r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.h90.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        dead();
        kotlinx.coroutines.q2 q2Var = this.f106851t;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        ni0.s sVarV1 = v1();
        if (sVarV1 != null) {
            sVarV1.P1 = false;
        }
        this.f106852u = false;
        up2.g.f374700a = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void t1() throws JSONException {
        long j16 = U0().f422690d.f64551s;
        y72.r rVarF = y72.m.f432745a.f(j16);
        StringBuilder sb6 = new StringBuilder("detachBlock feedId: ");
        sb6.append(j16);
        sb6.append(" director: ");
        sb6.append(rVarF);
        sb6.append(" isDetach: ");
        sb6.append(rVarF != null ? Boolean.valueOf(rVarF.i()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f106848q, sb6.toString(), null);
        boolean z16 = false;
        if (rVarF != null && !rVarF.i()) {
            z16 = true;
        }
        if (z16) {
            if (rVarF != null) {
                rVarF.g();
            }
            u1(rVarF);
            xh0.w wVarY1 = y1();
            if (wVarY1 != null) {
                ((xh0.t) wVarY1).E(v1());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u1(y72.r r4) throws org.json.JSONException {
        /*
            r3 = this;
            java.lang.String r0 = r3.f106848q
            java.lang.String r1 = "fluentSwitchLiveRootEnd"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            boolean r0 = r4 instanceof y72.i
            if (r0 == 0) goto Le
            r0 = 1
            goto L10
        Le:
            boolean r0 = r4 instanceof y72.d
        L10:
            if (r0 == 0) goto L3f
            xd2.m r4 = r3.U0()
            com.tencent.mm.live.api.LiveConfig r4 = r4.f422690d
            long r0 = r4.f64551s
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            if (r4 == 0) goto L35
            up2.e r0 = up2.g.f374700a
            if (r0 == 0) goto L2b
            long r0 = r0.f374677a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L2c
        L2b:
            r0 = r2
        L2c:
            boolean r4 = kotlin.jvm.internal.o.b(r0, r4)
            if (r4 == 0) goto L33
            goto L35
        L33:
            r4 = r2
            goto L37
        L35:
            up2.e r4 = up2.g.f374700a
        L37:
            if (r4 == 0) goto L6d
            r0 = 0
            r1 = 0
            r4.h(r1, r0, r1)
            goto L6d
        L3f:
            boolean r4 = r4 instanceof y72.f
            if (r4 == 0) goto L6d
            xd2.m r4 = r3.U0()
            com.tencent.mm.live.api.LiveConfig r4 = r4.f422690d
            long r0 = r4.f64551s
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            if (r4 == 0) goto L66
            up2.e r0 = up2.g.f374700a
            if (r0 == 0) goto L5c
            long r0 = r0.f374677a
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L5d
        L5c:
            r0 = r2
        L5d:
            boolean r4 = kotlin.jvm.internal.o.b(r0, r4)
            if (r4 == 0) goto L64
            goto L66
        L64:
            r4 = r2
            goto L68
        L66:
            up2.e r4 = up2.g.f374700a
        L68:
            if (r4 == 0) goto L6d
            r4.j()
        L6d:
            com.tencent.mm.plugin.finder.live.view.k0 r4 = r3.X0()
            if (r4 != 0) goto L74
            goto L79
        L74:
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.setAlpha(r0)
        L79:
            android.view.ViewGroup r4 = r3.f3734d
            android.content.Context r0 = r4.getContext()
            boolean r1 = r0 instanceof com.tencent.mm.ui.MMActivity
            if (r1 == 0) goto L86
            r2 = r0
            com.tencent.mm.ui.MMActivity r2 = (com.tencent.mm.ui.MMActivity) r2
        L86:
            if (r2 == 0) goto La9
            android.view.Window r0 = r2.getWindow()
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            if (r0 == 0) goto L99
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L99
            r0.setBackgroundColor(r1)
        L99:
            android.view.View r4 = r4.getRootView()
            r0 = 2131305519(0x7f09242f, float:1.8229211E38)
            android.view.View r4 = r4.findViewById(r0)
            if (r4 == 0) goto La9
            r4.setBackgroundColor(r1)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.h90.u1(y72.r):void");
    }

    public final ni0.s v1() {
        md2.k4 k4Var = md2.k4.f304092a;
        aj0.c cVar = this.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        if (!k4Var.X1(((com.tencent.mm.plugin.finder.live.view.k0) cVar).getBuContext())) {
            return ni0.b.T1.c(U0().f422690d.f64540e);
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        ei0.v0 v0Var = qb2.nc.f334685c;
        if (v0Var instanceof di0.b) {
            return (di0.b) v0Var;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:348:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0407 A[Catch: all -> 0x02b7, TryCatch #2 {all -> 0x02b7, blocks: (B:425:0x0290, B:428:0x029c, B:432:0x02be, B:434:0x02c6, B:437:0x0330, B:439:0x0336, B:442:0x033e, B:444:0x0344, B:445:0x035a, B:447:0x0372, B:450:0x0378, B:452:0x037e, B:454:0x0388, B:457:0x038e, B:459:0x0394, B:464:0x03cd, B:467:0x03e1, B:469:0x03e5, B:473:0x03ee, B:482:0x0468, B:478:0x0407, B:481:0x040d, B:465:0x03d5), top: B:626:0x0290 }] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x054a  */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33, types: [com.tencent.mm.live.core.view.LiveVideoView, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.live.plugin.x80 w1(com.tencent.rtmp.TXLivePlayConfig r31, boolean r32, di5.a r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1987
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.h90.w1(com.tencent.rtmp.TXLivePlayConfig, boolean, di5.a):com.tencent.mm.plugin.finder.live.plugin.x80");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        alive();
    }

    public final xh0.w y1() {
        ni0.s sVarV1 = v1();
        if (sVarV1 != null) {
            return sVarV1.G1.f356126a;
        }
        return null;
    }

    public final TXCloudVideoView z1() {
        LiveVideoView txLivePlayerPreview = this.f106849r;
        kotlin.jvm.internal.o.f(txLivePlayerPreview, "txLivePlayerPreview");
        return txLivePlayerPreview;
    }
}
