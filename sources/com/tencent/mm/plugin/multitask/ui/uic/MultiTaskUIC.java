package com.tencent.mm.plugin.multitask.ui.uic;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Looper;
import android.os.Vibrator;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.dynamicbackground.view.GradientColorBackgroundView;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.m0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.plugin.multitask.u0;
import com.tencent.mm.plugin.multitask.ui.MultiTaskPanelContainer;
import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.plugin.multitask.ui.panel.MultiTaskContainerView;
import com.tencent.mm.plugin.multitask.w0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dl.oh;
import f93.d;
import g4.u1;
import h93.h;
import io.flutter.embedding.android.FlutterSurfaceView;
import io.flutter.embedding.android.FlutterTextureView;
import io.flutter.embedding.android.FlutterView;
import is4.a;
import j93.b;
import j93.e;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import kw.m;
import l44.a0;
import nt0.kc;
import ph5.c0;
import q93.i;
import r35.g;
import r93.c;
import r93.e0;
import r93.f0;
import r93.g0;
import r93.h0;
import r93.j0;
import r93.l0;
import r93.v0;
import rd5.t0;
import rg0.j1;
import s65.n6;
import vk5.d0;
import w50.j;
import wk5.i0;
import wq4.ag4;
import wq4.bg4;
import wq4.dg4;

/* loaded from: classes9.dex */
public class MultiTaskUIC extends UIComponent implements w0, b, c {
    public static int D = 0;
    public static int E = 0;
    public static int F = 0;
    public static int G = 0;
    public static int H = 0;
    public static int I = 0;

    /* renamed from: J */
    public static int f141772J = 0;
    public static int K = 0;
    public static int L = 0;
    public static int M = 0;
    public static int N = 0;
    public static int P = 0;
    public static int Q = 0;
    public static int R = 0;
    public static int S = 0;
    public static int T = 0;
    public static int U = 0;
    public static int V = 0;
    public static float W = 0.2f;
    public boolean A;
    public Bundle B;

    /* renamed from: d */
    public e f141773d;

    /* renamed from: e */
    public View f141774e;

    /* renamed from: f */
    public i f141775f;

    /* renamed from: g */
    public ImageView f141776g;

    /* renamed from: h */
    public int f141777h;

    /* renamed from: i */
    public int f141778i;

    /* renamed from: m */
    public int f141779m;

    /* renamed from: n */
    public int f141780n;

    /* renamed from: o */
    public int f141781o;

    /* renamed from: p */
    public int f141782p;

    /* renamed from: q */
    public MultiTaskContainerView f141783q;

    /* renamed from: r */
    public DynamicBgContainer f141784r;

    /* renamed from: s */
    public GradientColorBackgroundView f141785s;

    /* renamed from: t */
    public final q3 f141786t;

    /* renamed from: u */
    public boolean f141787u;

    /* renamed from: v */
    public final MultiTaskUIC$homeTabChangedListener$1 f141788v;

    /* renamed from: w */
    public View f141789w;

    /* renamed from: x */
    public r93.b f141790x;

    /* renamed from: y */
    public boolean f141791y;

    /* renamed from: z */
    public Runnable f141792z;
    public static final f0 C = new f0(null);
    public static final float X = a.q(a3.f181960a);
    public static float Y = 1.6666666f;
    public static final float Z = 1.3333334f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC$homeTabChangedListener$1] */
    public MultiTaskUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f141777h = 6;
        this.f141778i = 6;
        this.f141779m = 9;
        this.f141780n = 3;
        this.f141786t = new q3(Looper.getMainLooper());
        final b0 b0Var = b0.f50648d;
        this.f141788v = new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC$homeTabChangedListener$1
            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                o.g(event, "event");
                oh ohVar = event.f51785g;
                if (ohVar != null) {
                    int i16 = ohVar.f213766a;
                    MultiTaskUIC multiTaskUIC = this.f141793d;
                    multiTaskUIC.f141782p = i16;
                    if (i16 == 0) {
                        multiTaskUIC.G3(true);
                    } else {
                        multiTaskUIC.G3(false);
                    }
                }
                return false;
            }
        };
        this.f141791y = true;
    }

    public static /* synthetic */ void b4(MultiTaskUIC multiTaskUIC, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28, boolean z29, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHome");
        }
        multiTaskUIC.a4((i16 & 1) != 0 ? true : z16, (i16 & 2) != 0 ? false : z17, (i16 & 4) != 0 ? false : z18, (i16 & 8) != 0 ? false : z19, (i16 & 16) != 0 ? false : z26, (i16 & 32) != 0 ? false : z27, (i16 & 64) != 0 ? false : z28, (i16 & 128) == 0 ? z29 : false);
    }

    public static /* synthetic */ void g4(MultiTaskUIC multiTaskUIC, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchToStaticBg");
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        if ((i16 & 4) != 0) {
            z18 = false;
        }
        multiTaskUIC.f4(z16, z17, z18);
    }

    public boolean B3() {
        if ((a3.q() && !j1.a()) || M3()) {
            return false;
        }
        r93.b bVar = this.f141790x;
        return bVar != null ? bVar.b() : true;
    }

    public final boolean C3(ViewGroup viewGroup) {
        int childCount = viewGroup != null ? viewGroup.getChildCount() : 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup != null ? viewGroup.getChildAt(i16) : null;
            if ((childAt instanceof FlutterView) || (childAt instanceof FlutterSurfaceView) || (childAt instanceof FlutterTextureView)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && C3((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    public boolean D3(int i16) {
        if (!j1.a()) {
            return false;
        }
        boolean zIsTeenMode = ((a0) n0.c(a0.class)).isTeenMode();
        int iOb = ((a0) n0.c(a0.class)).Ob();
        int iD3 = ((a0) n0.c(a0.class)).D3();
        int iX7 = ((a0) n0.c(a0.class)).X7();
        m2.j("MicroMsg.MultiTask.MinusScreenPanel", "onTeenModeDataChanged isTeenMode: %b, miniProgramOption: %d, bizAcctOption: %d, finderOption: %d", Boolean.valueOf(zIsTeenMode), Integer.valueOf(iOb), Integer.valueOf(iD3), Integer.valueOf(iX7));
        return zIsTeenMode && ((iOb == 2 && i16 == 1) || ((iD3 == 2 && (i16 == 2 || i16 == 26)) || (iX7 == 2 && i16 == 25)));
    }

    public void E3(View view, r93.b bVar, boolean z16) {
        if (j1.a() || !a3.q()) {
            if ((a3.q() || a3.v() || a3.m()) && i0.l(getActivity().getClass().getName(), "com.tencent.mm.ui.LauncherUI", false)) {
                this.f141789w = view;
                if (bVar == null) {
                    bVar = new h0();
                }
                this.f141790x = bVar;
                W3();
            }
        }
    }

    public boolean F3(KeyEvent event) {
        o.g(event, "event");
        if (event.getKeyCode() != 4) {
            return false;
        }
        i iVar = this.f141775f;
        if (!M3()) {
            return false;
        }
        b4(this, true, true, false, false, true, false, false, false, 224, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G3(boolean r9) {
        /*
            r8 = this;
            j93.e r0 = r8.f141773d
            if (r0 == 0) goto La9
            boolean r1 = r0.getCanSlide()
            int r2 = r8.f141781o
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L12
            int r2 = r8.f141782p
            if (r2 == 0) goto L1d
        L12:
            boolean r2 = r8.M3()
            if (r2 != 0) goto L1d
            r8.P3()
        L1b:
            r9 = r4
            goto L24
        L1d:
            boolean r2 = r8.P3()
            if (r2 == 0) goto L24
            goto L1b
        L24:
            boolean r2 = r8.Q3()
            r3 = 0
            java.lang.String r5 = "MicroMsg.MultiTask.MultiTaskUIC"
            if (r2 == 0) goto L39
            boolean r2 = r8.M3()
            if (r2 == 0) goto L39
            java.lang.String r9 = "enableScroll false, showSnapshot Already"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r3)
            r9 = r4
        L39:
            r93.b r2 = r8.f141790x
            r6 = 1
            if (r2 == 0) goto L46
            boolean r2 = r2.d()
            if (r2 != r6) goto L46
            r2 = r6
            goto L47
        L46:
            r2 = r4
        L47:
            if (r2 == 0) goto L55
            boolean r2 = r8.M3()
            if (r2 != 0) goto L55
            java.lang.String r9 = "enableScroll false, isHeaderOpen"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r3)
            r9 = r4
        L55:
            if (r9 == 0) goto L6b
            r93.b r2 = r8.f141790x
            if (r2 == 0) goto L67
            androidx.appcompat.app.AppCompatActivity r7 = r8.getActivity()
            boolean r2 = r2.c(r7)
            if (r2 != 0) goto L67
            r2 = r6
            goto L68
        L67:
            r2 = r4
        L68:
            if (r2 == 0) goto L6b
            r9 = r4
        L6b:
            if (r9 == 0) goto L87
            boolean r2 = r8.M3()
            if (r2 != 0) goto L87
            r93.b r2 = r8.f141790x
            if (r2 == 0) goto L7e
            boolean r2 = r2.e()
            if (r2 != r6) goto L7e
            goto L7f
        L7e:
            r6 = r4
        L7f:
            if (r6 == 0) goto L87
            java.lang.String r9 = "enableScroll false, isVasUIForeground"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r3)
            goto L88
        L87:
            r4 = r9
        L88:
            if (r1 != r4) goto L8b
            return
        L8b:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "enableSlide: "
            r9.<init>(r1)
            r9.append(r4)
            java.lang.String r1 = ", currentTabIndex:"
            r9.append(r1)
            int r1 = r8.f141782p
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r3)
            r0.setCanSlide(r4)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC.G3(boolean):void");
    }

    public void I3(MultiTaskInfo taskInfo) {
        Bitmap bitmapD;
        o.g(taskInfo, "taskInfo");
        try {
            View view = this.f141774e;
            if (view != null && (bitmapD = g.d(view, view.getWidth(), view.getHeight(), true, Bitmap.Config.RGB_565)) != null) {
                String strB = u0.f141695a.b("Home");
                if (w6.k(strB)) {
                    w6.h(strB);
                }
                x.z0(bitmapD, 100, Bitmap.CompressFormat.JPEG, strB, true);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.MultiTask.MultiTaskUIC", "snapshot bitmap failed", th6);
        }
        g4(this, false, true, false, 4, null);
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "enterFullScreenMode, id:" + taskInfo.field_id, null);
    }

    public final MultiTaskInfo J3() {
        r93.b bVar = this.f141790x;
        Object objA = bVar != null ? bVar.a() : null;
        if (objA instanceof MultiTaskInfo) {
            return (MultiTaskInfo) objA;
        }
        return null;
    }

    public boolean K3() {
        h hVarA;
        i iVar = this.f141775f;
        if (iVar == null || (hVarA = iVar.a(0, "MultiTaskForMinusScreen")) == null) {
            return false;
        }
        e0 e0Var = (e0) hVarA;
        return (e0Var.f343566g.isEmpty() ^ true) && e0Var.f343565f;
    }

    public final void L3(boolean z16) {
        h hVarA;
        i iVar = this.f141775f;
        if (iVar == null || (hVarA = iVar.a(1048576, "MultiTaskForSnapshotMinusScreen")) == null || !(hVarA instanceof r93.u0)) {
            return;
        }
        r93.u0 u0Var = (r93.u0) hVarA;
        u0Var.K3();
        u0Var.L3();
        if (z16) {
            ((t0) t0.f344539d).B(new j0(this));
        }
    }

    public boolean M3() {
        e eVar = this.f141773d;
        return eVar != null && eVar.getCurItem() == 0;
    }

    public void N3(int i16) {
        boolean zQ3 = Q3();
        dg4 dg4Var = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getActivity(), 5, dg4.class);
        if (dg4Var != null) {
            if (i16 == 1) {
                dg4Var.set(10, new ag4());
                ag4 ag4Var = (ag4) dg4Var.getCustom(10);
                if (ag4Var != null) {
                    ag4Var.set(1, Long.valueOf(i16));
                }
                ag4 ag4Var2 = (ag4) dg4Var.getCustom(10);
                if (ag4Var2 != null) {
                    ag4Var2.set(0, Long.valueOf(kc.c()));
                }
                ag4 ag4Var3 = (ag4) dg4Var.getCustom(10);
                if (ag4Var3 == null) {
                    return;
                }
                ag4Var3.set(5, Boolean.valueOf(!zQ3));
                return;
            }
            if (i16 == 2) {
                dg4Var.set(11, new ag4());
                ag4 ag4Var4 = (ag4) dg4Var.getCustom(11);
                if (ag4Var4 != null) {
                    ag4Var4.set(1, Long.valueOf(i16));
                }
                ag4 ag4Var5 = (ag4) dg4Var.getCustom(11);
                if (ag4Var5 != null) {
                    ag4Var5.set(0, Long.valueOf(kc.c()));
                }
                ag4 ag4Var6 = (ag4) dg4Var.getCustom(11);
                if (ag4Var6 == null) {
                    return;
                }
                ag4Var6.set(5, Boolean.valueOf(!zQ3));
                return;
            }
            if (i16 != 3) {
                return;
            }
            dg4Var.set(12, new ag4());
            ag4 ag4Var7 = (ag4) dg4Var.getCustom(12);
            if (ag4Var7 != null) {
                ag4Var7.set(1, Long.valueOf(i16));
            }
            ag4 ag4Var8 = (ag4) dg4Var.getCustom(12);
            if (ag4Var8 != null) {
                ag4Var8.set(0, Long.valueOf(kc.c()));
            }
            ag4 ag4Var9 = (ag4) dg4Var.getCustom(12);
            if (ag4Var9 == null) {
                return;
            }
            ag4Var9.set(5, Boolean.valueOf(!zQ3));
        }
    }

    public void O3(int i16) {
        ag4 ag4Var;
        if (this.f141779m == 9) {
            this.f141779m = 3;
        }
        i iVar = this.f141775f;
        h hVarA = iVar != null ? iVar.a(0, "MultiTaskForMinusScreen") : null;
        e0 e0Var = hVarA instanceof e0 ? (e0) hVarA : null;
        this.f141780n = e0Var != null && (((long) e0Var.f343566g.size()) > 1L ? 1 : (((long) e0Var.f343566g.size()) == 1L ? 0 : -1)) == 0 ? 2 : 1;
        dg4 dg4Var = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getActivity(), 5, dg4.class);
        if (dg4Var != null) {
            if (i16 == 1) {
                ag4 ag4Var2 = (ag4) dg4Var.getCustom(10);
                if (ag4Var2 != null) {
                    ag4Var2.set(1, Long.valueOf(i16));
                    ag4Var2.set(4, Long.valueOf(this.f141780n));
                    ag4Var2.set(2, Long.valueOf(this.f141779m));
                    if (kc.c() >= ag4Var2.getLong(0)) {
                        ag4Var2.set(3, Long.valueOf(ag4Var2.getLong(3) + (kc.c() - ag4Var2.getLong(0))));
                        ag4Var2.set(0, Long.valueOf(kc.c()));
                    }
                    d.f227531a.b(ag4Var2);
                    dg4Var.set(10, null);
                    return;
                }
                return;
            }
            if (i16 != 2) {
                if (i16 == 3 && (ag4Var = (ag4) dg4Var.getCustom(12)) != null) {
                    ag4Var.set(1, Long.valueOf(i16));
                    ag4Var.set(4, Long.valueOf(this.f141780n));
                    ag4Var.set(2, Long.valueOf(this.f141779m));
                    if (kc.c() >= ag4Var.getLong(0)) {
                        ag4Var.set(3, Long.valueOf(ag4Var.getLong(3) + (kc.c() - ag4Var.getLong(0))));
                        ag4Var.set(0, Long.valueOf(kc.c()));
                    }
                    d.f227531a.b(ag4Var);
                    dg4Var.set(12, null);
                    return;
                }
                return;
            }
            ag4 ag4Var3 = (ag4) dg4Var.getCustom(11);
            if (ag4Var3 != null) {
                if (!ag4Var3.getBoolean(5)) {
                    m2.j("MicroMsg.MultiTask.MultiTaskUIC", "EduTypeEnterReport is skip", null);
                    return;
                }
                ag4Var3.set(1, Long.valueOf(i16));
                ag4Var3.set(4, Long.valueOf(this.f141780n));
                ag4Var3.set(2, Long.valueOf(this.f141779m));
                if (this.f141779m != 7 && kc.c() >= ag4Var3.getLong(0)) {
                    ag4Var3.set(3, Long.valueOf(ag4Var3.getLong(3) + (kc.c() - ag4Var3.getLong(0))));
                    ag4Var3.set(0, Long.valueOf(kc.c()));
                }
                d.f227531a.b(ag4Var3);
                dg4Var.set(11, null);
            }
        }
    }

    public final boolean P3() {
        return ((i1) ((com.tencent.mm.plugin.multitask.j0) n0.c(com.tencent.mm.plugin.multitask.j0.class))).Pa();
    }

    public final boolean Q3() {
        h hVarA;
        i iVar = this.f141775f;
        if (iVar == null || (hVarA = iVar.a(1048576, "MultiTaskForSnapshotMinusScreen")) == null) {
            return false;
        }
        return ((r93.u0) hVarA).M3();
    }

    public final void R3(boolean z16) {
        if (M3()) {
            if (z16) {
                dg4 dg4Var = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getActivity(), 5, dg4.class);
                if (dg4Var != null) {
                    ag4 ag4Var = (ag4) dg4Var.getCustom(11);
                    if (ag4Var != null) {
                        ag4Var.set(0, Long.valueOf(kc.c()));
                        ag4Var.set(5, Boolean.TRUE);
                    }
                    ag4 ag4Var2 = (ag4) dg4Var.getCustom(10);
                    if (ag4Var2 != null) {
                        ag4Var2.set(0, Long.valueOf(kc.c()));
                        ag4Var2.set(5, Boolean.TRUE);
                    }
                    ag4 ag4Var3 = (ag4) dg4Var.getCustom(12);
                    if (ag4Var3 != null) {
                        ag4Var3.set(0, Long.valueOf(kc.c()));
                        ag4Var3.set(5, Boolean.TRUE);
                        return;
                    }
                    return;
                }
                return;
            }
            dg4 dg4Var2 = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getActivity(), 5, dg4.class);
            if (dg4Var2 != null) {
                ag4 ag4Var4 = (ag4) dg4Var2.getCustom(11);
                if (ag4Var4 != null && kc.c() >= ag4Var4.getLong(0) && !dg4Var2.getBoolean(9) && ag4Var4.getBoolean(5)) {
                    ag4Var4.set(3, Long.valueOf(ag4Var4.getLong(3) + (kc.c() - ag4Var4.getLong(0))));
                    ag4Var4.set(0, Long.valueOf(kc.c()));
                }
                ag4 ag4Var5 = (ag4) dg4Var2.getCustom(10);
                if (ag4Var5 != null && kc.c() >= ag4Var5.getLong(0) && !dg4Var2.getBoolean(9)) {
                    ag4Var5.set(3, Long.valueOf(ag4Var5.getLong(3) + (kc.c() - ag4Var5.getLong(0))));
                    ag4Var5.set(0, Long.valueOf(kc.c()));
                }
                ag4 ag4Var6 = (ag4) dg4Var2.getCustom(12);
                if (ag4Var6 == null || kc.c() < ag4Var6.getLong(0) || dg4Var2.getBoolean(9)) {
                    return;
                }
                ag4Var6.set(3, Long.valueOf(ag4Var6.getLong(3) + (kc.c() - ag4Var6.getLong(0))));
                ag4Var6.set(0, Long.valueOf(kc.c()));
            }
        }
    }

    public void S3(boolean z16) {
        bg4 bg4Var;
        if (M3()) {
            if (z16) {
                dg4 dg4Var = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getActivity(), 5, dg4.class);
                if (dg4Var == null || ((bg4) dg4Var.getCustom(7)) == null) {
                    return;
                }
                dg4Var.set(1, Long.valueOf(kc.c()));
                return;
            }
            dg4 dg4Var2 = (dg4) ((y80.e) ((z80.e) n0.c(z80.e.class))).ya(getActivity(), 5, dg4.class);
            if (dg4Var2 == null || (bg4Var = (bg4) dg4Var2.getCustom(7)) == null || kc.c() < dg4Var2.getLong(1) || dg4Var2.getBoolean(9)) {
                return;
            }
            bg4Var.set(5, Long.valueOf(bg4Var.getLong(5) + (kc.c() - dg4Var2.getLong(1))));
            dg4Var2.set(1, Long.valueOf(kc.c()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:455:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x04b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T3(android.view.View r28, int r29) {
        /*
            Method dump skipped, instructions count: 1261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC.T3(android.view.View, int):void");
    }

    public void U3(View view, float f16) {
        float f17;
        h hVarB;
        i iVar = this.f141775f;
        if (iVar != null && (hVarB = iVar.b(1048576, "MultiTaskForSnapshotMinusScreen")) != null && (hVarB instanceof r93.u0)) {
            r93.u0 u0Var = (r93.u0) hVarB;
            if (u0Var.M3()) {
                float f18 = 1;
                int i16 = T;
                int i17 = s93.b.f354100b;
                float width = f18 - (((i16 + i17) + 0) / u0Var.getRootView().getWidth());
                float f19 = f16 >= width ? (f16 - width) / (f18 - width) : 0.0f;
                u0Var.getRootView().setTranslationX((-r4) + ((T + i17 + 0) * f19));
            }
        }
        float width2 = ((this.f141783q != null ? r0.getWidth() : F) * W) / ((this.f141783q != null ? r4.getWidth() : F) - T);
        i iVar2 = this.f141775f;
        h hVarA = iVar2 != null ? iVar2.a(0, "MultiTaskForMinusScreen") : null;
        e0 e0Var = hVarA instanceof e0 ? (e0) hVarA : null;
        float f26 = 1;
        float f27 = f26 - width2;
        float f28 = f16 >= f27 ? (f16 - f27) / (f26 - f27) : 0.0f;
        if (e0Var != null) {
            e0Var.P3(view, f16, f28);
        }
        if (this.f141783q != null) {
            float width3 = r9.getWidth() * 0.18f;
            float width4 = (r9.getWidth() - T) * f16;
            if (width4 < width3) {
                float f29 = width4 / width3;
                f17 = 1.0f - ((f29 * f29) * f29);
            } else {
                f17 = 0.0f;
            }
            ImageView imageView = this.f141776g;
            if (imageView == null) {
                return;
            }
            imageView.setAlpha(f17 >= 0.0f ? f17 > 1.0f ? 1.0f : f17 : 0.0f);
        }
    }

    public void V3(View view, j93.c previousState, j93.c newState) {
        DynamicBgContainer dynamicBgContainer;
        Resources resources;
        Configuration configuration;
        o.g(previousState, "previousState");
        o.g(newState, "newState");
        previousState.toString();
        newState.toString();
        if (newState != previousState) {
            int i16 = 2;
            if (!M3()) {
                j93.c cVar = j93.c.f278652e;
                if (previousState == cVar && (resources = getActivity().getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                    int i17 = configuration.orientation;
                }
                if (!Q3() && previousState == cVar && newState == j93.c.f278655h) {
                    e4();
                }
            }
            int iOrdinal = newState.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                i16 = 0;
            } else if (iOrdinal == 4) {
                i16 = 1;
            }
            r93.b bVar = this.f141790x;
            if (bVar != null) {
                bVar.g(i16, 1 ^ (M3() ? 1 : 0));
            }
        }
        if (newState != previousState && newState == j93.c.f278652e) {
            g4(this, false, false, false, 6, null);
        }
        if (newState != previousState && Q3()) {
            if (newState == j93.c.f278651d) {
                DynamicBgContainer dynamicBgContainer2 = this.f141784r;
                if (dynamicBgContainer2 != null) {
                    dynamicBgContainer2.setGradientBgViewVisibility(0);
                }
            } else if (newState == j93.c.f278652e && (dynamicBgContainer = this.f141784r) != null) {
                dynamicBgContainer.setGradientBgViewVisibility(8);
            }
        }
        i iVar = this.f141775f;
        h hVarA = iVar != null ? iVar.a(0, "MultiTaskForMinusScreen") : null;
        e0 e0Var = hVarA instanceof e0 ? (e0) hVarA : null;
        if (newState == j93.c.f278652e && !P3()) {
            MultiTaskContainerView multiTaskContainerView = this.f141783q;
            if (multiTaskContainerView != null) {
                multiTaskContainerView.f141762h = 0.0f;
                multiTaskContainerView.invalidate();
            }
            ImageView imageView = this.f141776g;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
            }
            if (e0Var != null) {
                e0Var.P3(view, 0.0f, 0.0f);
                return;
            }
            return;
        }
        if (newState == j93.c.f278651d) {
            MultiTaskContainerView multiTaskContainerView2 = this.f141783q;
            if (multiTaskContainerView2 != null) {
                multiTaskContainerView2.f141762h = 1.0f;
                multiTaskContainerView2.invalidate();
            }
            ImageView imageView2 = this.f141776g;
            if (imageView2 != null) {
                imageView2.setAlpha(0.0f);
            }
            if (e0Var != null) {
                e0Var.P3(view, 1.0f, 0.0f);
            }
        }
    }

    public final boolean W3() throws Resources.NotFoundException {
        Resources resources;
        DisplayMetrics displayMetrics;
        View viewJ;
        View view = this.f141789w;
        View view2 = null;
        if ((view != null ? view.getParent() : null) != null) {
            View view3 = this.f141789w;
            if (((view3 != null ? view3.getParent() : null) instanceof ViewGroup) && this.f141774e == null) {
                View view4 = this.f141789w;
                ViewParent parent = view4 != null ? view4.getParent() : null;
                o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) parent;
                FrameLayout frameLayout = new FrameLayout(getActivity());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                View view5 = this.f141789w;
                ViewParent parent2 = view5 != null ? view5.getParent() : null;
                o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                Iterator it = d0.v(new u1((ViewGroup) parent2)).iterator();
                while (it.hasNext()) {
                    n6.b(frameLayout, (View) it.next());
                }
                w50.i iVar = (w50.i) n0.c(w50.i.class);
                AppCompatActivity context = getActivity();
                ((j) iVar).getClass();
                o.g(context, "context");
                DynamicBgContainer dynamicBgContainer = new DynamicBgContainer(context, null, 0, 6, null);
                dynamicBgContainer.setVisibility(8);
                dynamicBgContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(dynamicBgContainer);
                GradientColorBackgroundView gradientColorBackgroundView = new GradientColorBackgroundView(getActivity());
                gradientColorBackgroundView.setBackground(null);
                gradientColorBackgroundView.setVisibility(8);
                gradientColorBackgroundView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                viewGroup.addView(gradientColorBackgroundView);
                dynamicBgContainer.setGradientBgView(gradientColorBackgroundView);
                m2.j("MicroMsg.MultiTask.MultiTaskUIC", "create panel launcher", null);
                this.f141774e = frameLayout;
                this.f141784r = dynamicBgContainer;
                this.f141785s = dynamicBgContainer.getGradientBgView();
                androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
                this.f141776g = (supportActionBar == null || (viewJ = supportActionBar.j()) == null) ? null : (ImageView) viewJ.findViewById(R.id.actionbar_up_indicator_btn);
                ((i1) n0.c(i1.class)).Ra(2, v0.class);
                ((i1) n0.c(i1.class)).Ra(26, v0.class);
                ((i1) n0.c(i1.class)).Ra(0, e0.class);
                ((i1) n0.c(i1.class)).Ra(1, r93.a.class);
                ((i1) n0.c(i1.class)).Ra(28, r93.e.class);
                ((i1) n0.c(i1.class)).Ra(29, r93.e.class);
                ((m) ((lw.d0) n0.c(lw.d0.class))).getClass();
                ((i1) n0.c(i1.class)).Ra(4, my4.b.class);
                ((i1) n0.c(i1.class)).Ra(1048576, r93.u0.class);
                ((y80.e) ((z80.e) n0.c(z80.e.class))).Ca(getActivity(), new qo3.c(c0.i("WebViewUI", "FinderLongVideoTimelineUI", "NoteEditorUI", "MiniQBReaderUI", "AppAttachDownloadUI", "ChooseMsgFileShowUI", "TopStoryFSVideoUI", "TopStoryMultiTaskListVideoUI", "LuggageGameWebViewUI"), dg4.class, 5, true));
                ((i1) n0.c(i1.class)).getClass();
                i1.f141634w = this;
                if (this.f141773d == null) {
                    e eVar = new e(getActivity());
                    eVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    m2.j("MicroMsg.MultiTask.MultiTaskUIC", "create panel view", null);
                    C.a(a.B(a3.f181960a), a.k(a3.f181960a));
                    if (this.f141775f == null) {
                        this.f141775f = new i(getActivity(), this.B);
                    }
                    View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.c46, (ViewGroup) null);
                    o.e(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                    MultiTaskContainerView multiTaskContainerView = (MultiTaskContainerView) frameLayout2.findViewById(R.id.jxo);
                    this.f141783q = multiTaskContainerView;
                    if (multiTaskContainerView != null) {
                        AppCompatActivity activity = getActivity();
                        o.g(activity, "activity");
                        multiTaskContainerView.f141763i = lk.a(multiTaskContainerView.getContext(), 4);
                        multiTaskContainerView.f141764m = lk.a(multiTaskContainerView.getContext(), 8);
                        multiTaskContainerView.f141766o = lk.a(multiTaskContainerView.getContext(), 5) + multiTaskContainerView.f141764m;
                        multiTaskContainerView.f141767p = lk.a(multiTaskContainerView.getContext(), 20) + multiTaskContainerView.f141764m;
                        multiTaskContainerView.f141765n = (lk.a(multiTaskContainerView.getContext(), 48) / 2) + nk.i(a3.f181960a, -1);
                        Paint paint = multiTaskContainerView.f141760f;
                        paint.setColor(multiTaskContainerView.getResources().getColor(R.color.zj));
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(lk.a(multiTaskContainerView.getContext(), 1));
                        paint.setFlags(1);
                        Paint paint2 = multiTaskContainerView.f141761g;
                        paint2.setColor(multiTaskContainerView.getResources().getColor(R.color.zj));
                        paint2.setStyle(Paint.Style.FILL);
                        paint2.setFlags(1);
                    }
                    frameLayout2.setDrawingCacheEnabled(false);
                    i iVar2 = this.f141775f;
                    if (iVar2 != null) {
                        if (iVar2.f333980h == null) {
                            View viewInflate2 = iVar2.f333976d.getLayoutInflater().inflate(R.layout.c47, (ViewGroup) null);
                            MultiTaskPanelContainer multiTaskPanelContainer = (MultiTaskPanelContainer) viewInflate2.findViewById(R.id.jv6);
                            iVar2.f333979g = multiTaskPanelContainer;
                            if (multiTaskPanelContainer != null) {
                                MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
                                multiTaskInfo.field_id = "MultiTaskForMinusScreen";
                                h hVarC = iVar2.c(multiTaskInfo);
                                if (hVarC != null) {
                                    hVarC.getRootView().setPadding(0, 0, T, 0);
                                    ((e0) hVarC).f343573q = iVar2;
                                }
                                d93.b bVarFa = ((i1) n0.c(i1.class)).Fa();
                                if (bVarFa != null) {
                                    bVarFa.D3(iVar2.f333976d, iVar2);
                                }
                                ((a0) n0.c(a0.class)).Cc(iVar2.f334002p);
                                iVar2.f334001o.alive();
                                h hVarA = iVar2.a(0, "MultiTaskForMinusScreen");
                                if (hVarA != null) {
                                }
                                iVar2.onStart();
                                iVar2.onResume();
                            }
                            iVar2.f333980h = viewInflate2;
                        }
                        view2 = iVar2.f333980h;
                    }
                    frameLayout2.addView(view2, new ViewGroup.LayoutParams(-1, -1));
                    int i16 = (int) ((F - T) * 1.0f);
                    frameLayout2.setPadding(0, 0, i16, 0);
                    eVar.addView(frameLayout, 0, new ViewGroup.LayoutParams(-1, -1));
                    eVar.addView(frameLayout2, 1, new ViewGroup.LayoutParams(-1, -1));
                    Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(eVar.getContext(), R.anim.cg);
                    j93.d dVar = new j93.d(eVar);
                    o.d(interpolatorLoadInterpolator);
                    Context context2 = eVar.getContext();
                    o.f(context2, "getContext(...)");
                    eVar.f278659d = new w83.d(context2, eVar, dVar, interpolatorLoadInterpolator, null);
                    Context context3 = eVar.getContext();
                    float fG = (context3 == null || (resources = context3.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? a.g(eVar.getContext()) : displayMetrics.density;
                    float f16 = 100 * fG;
                    float f17 = 300 * fG;
                    w83.d dVar2 = eVar.f278659d;
                    if (dVar2 != null) {
                        dVar2.f389827n = f16;
                    }
                    if (dVar2 != null) {
                        dVar2.f389826m = f17;
                    }
                    Object systemService = eVar.getContext().getSystemService("vibrator");
                    o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                    eVar.f278663h = (Vibrator) systemService;
                    eVar.setSlideLeft(false);
                    eVar.setPanelWidth(F);
                    eVar.setPanelExpose(T);
                    eVar.setExtraSlideRange(i16);
                    if (oj.C()) {
                        eVar.setCoveredFadeColor(5066061);
                    } else {
                        eVar.setCoveredFadeColor(3618127);
                    }
                    eVar.setOverlayed(true);
                    synchronized (eVar.f278665m) {
                        eVar.f278665m.add(this);
                    }
                    eVar.setFadeOnClickListener(new g0(this));
                    eVar.i(1, false);
                    this.f141773d = eVar;
                }
                viewGroup.addView(this.f141773d);
            }
        }
        return this.f141774e != null;
    }

    public final void X3() {
        if (M3()) {
            getActivity().setRequestedOrientation(1);
            return;
        }
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences(a3.e(), 0);
        o.f(sharedPreferences, "getSharedPreferences(...)");
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "set ScreenOrientation\uff0cnow is \uff1a %s", Boolean.valueOf(sharedPreferences.getBoolean("settings_landscape_mode", false)));
        if (sharedPreferences.getBoolean("settings_landscape_mode", false)) {
            getActivity().setRequestedOrientation(-1);
        } else {
            getActivity().setRequestedOrientation(1);
        }
    }

    public void Y3(boolean z16) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "showHome, smoothScroll:" + z16, null);
        b4(this, z16, false, false, false, false, false, false, false, 252, null);
    }

    public final void a4(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28, boolean z29) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "showHome, smoothScroll:" + z16 + ", fromClick:" + z17 + ", fromSwipe:" + z17 + ", fromFullSwipe:" + z19 + ", fromSysClick:" + z26 + ", fromFadeClick:" + z27 + ", fromDeleteAll:" + z28, null);
        if (z17) {
            if (z26) {
                this.f141778i = 8;
            } else if (z29) {
                this.f141778i = 2;
            } else {
                this.f141778i = 4;
            }
        } else if (z18) {
            this.f141778i = 1;
        } else {
            this.f141778i = 3;
        }
        if (z26) {
            this.f141779m = 8;
        } else if (z27) {
            this.f141779m = 2;
        } else if (z29) {
            this.f141779m = 5;
        } else if (z19) {
            this.f141779m = 7;
        } else if (z28) {
            this.f141779m = 6;
        } else if (z17) {
            this.f141779m = 1;
        } else if (z18) {
            this.f141779m = 3;
        } else {
            this.f141779m = 9;
        }
        GradientColorBackgroundView gradientColorBackgroundView = this.f141785s;
        if (gradientColorBackgroundView != null) {
            gradientColorBackgroundView.setVisibility(0);
        }
        GradientColorBackgroundView gradientColorBackgroundView2 = this.f141785s;
        if (gradientColorBackgroundView2 != null) {
            gradientColorBackgroundView2.setAlpha(1.0f);
        }
        e eVar = this.f141773d;
        if (eVar != null) {
            eVar.i(1, z16);
        }
        if (z16) {
            return;
        }
        d4();
    }

    public boolean c4(boolean z16, int i16) {
        Configuration configuration;
        Resources resources = getActivity().getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            int i17 = configuration.orientation;
        }
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "showPanel, smoothScroll:" + z16, null);
        boolean zW3 = W3();
        this.f141786t.postUI(new l0(this, i16, z16));
        return zW3;
    }

    public final void d4() {
        oh5.f0 f0Var;
        h hVarB;
        h hVarA;
        i iVar = this.f141775f;
        if (iVar == null || (hVarB = iVar.b(1048576, "MultiTaskForSnapshotMinusScreen")) == null) {
            f0Var = null;
        } else {
            i iVar2 = this.f141775f;
            if (iVar2 != null && (hVarA = iVar2.a(0, "MultiTaskForMinusScreen")) != null) {
                ((e0) hVarA).R3(((r93.u0) hVarB).f343632e, false, false);
                L3(false);
            }
            ((r93.u0) hVarB).L3();
            G3(true);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            L3(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e4() {
        /*
            r6 = this;
            j93.e r0 = r6.f141773d
            boolean r0 = r6.C3(r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L27
            r93.b r0 = r6.f141790x
            if (r0 == 0) goto L13
            boolean r0 = r0.b()
            goto L14
        L13:
            r0 = r2
        L14:
            if (r0 == 0) goto L27
            qy1.d r0 = qy1.d.g()
            com.tencent.mm.repairer.config.multitask.RepairerConfigGlobalDynamicBg r3 = new com.tencent.mm.repairer.config.multitask.RepairerConfigGlobalDynamicBg
            r3.<init>()
            int r0 = r0.c(r3)
            if (r0 != r2) goto L27
            r0 = r2
            goto L28
        L27:
            r0 = r1
        L28:
            r6.f141791y = r0
            o93.a r0 = o93.a.f317424a
            androidx.appcompat.app.AppCompatActivity r0 = r6.getActivity()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            java.util.Set r3 = o93.a.f317425b
            boolean r0 = ph5.n0.M(r3, r0)
            if (r0 == 0) goto L42
            r6.f141791y = r1
        L42:
            boolean r0 = r6.f141791y
            java.lang.String r3 = "MicroMsg.MultiTask.MultiTaskUIC"
            r4 = 0
            if (r0 != 0) goto L52
            java.lang.String r0 = "force switchToStaticBg"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            r6.f4(r1, r2, r2)
            return
        L52:
            boolean r0 = r6.A
            if (r0 != 0) goto L83
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r5 = iw1.d0.clicfg_multitask_minimize_disable_dynamic_bg
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r5, r1)
            if (r0 != r2) goto L69
            goto L83
        L69:
            java.lang.String r0 = "virbg: switchToDynamicBg"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            r6.A = r2
            java.lang.Runnable r0 = r6.f141792z
            if (r0 == 0) goto L7c
            com.tencent.mm.sdk.platformtools.q3 r1 = r6.f141786t
            r1.removeCallbacks(r0)
            r6.f141792z = r4
        L7c:
            com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer r0 = r6.f141784r
            if (r0 == 0) goto L83
            r0.a()
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC.e4():void");
    }

    public void f4(boolean z16, boolean z17, boolean z18) {
        if (this.A || z18) {
            m2.j("MicroMsg.MultiTask.MultiTaskUIC", "virbg: switchToStaticBg", null);
            this.A = false;
            if (this.f141784r != null) {
                GradientColorBackgroundView gradientColorBackgroundView = this.f141785s;
                if (gradientColorBackgroundView != null) {
                    gradientColorBackgroundView.setVisibility(0);
                }
                GradientColorBackgroundView gradientColorBackgroundView2 = this.f141785s;
                if (gradientColorBackgroundView2 != null) {
                    gradientColorBackgroundView2.setAlpha(1.0f);
                }
            }
            if (!z16) {
                DynamicBgContainer dynamicBgContainer = this.f141784r;
                if (dynamicBgContainer != null) {
                    dynamicBgContainer.b(z17);
                    return;
                }
                return;
            }
            Runnable runnable = this.f141792z;
            q3 q3Var = this.f141786t;
            if (runnable != null) {
                q3Var.removeCallbacks(runnable);
                this.f141792z = null;
            }
            r93.i0 i0Var = new r93.i0(this);
            this.f141792z = i0Var;
            q3Var.postDelayed(i0Var, 500L);
        }
    }

    public final void h4(int i16) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "updateLoadingMode, loadingMode:" + i16, null);
        MultiTaskContainerView multiTaskContainerView = this.f141783q;
        if (multiTaskContainerView != null) {
            multiTaskContainerView.f141768q = i16;
            multiTaskContainerView.invalidate();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onBeforeFinish", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        C.a(a.B(a3.f181960a), a.k(a3.f181960a));
        int i16 = newConfig.orientation;
        this.f141781o = i16;
        if (i16 != 2 || M3()) {
            G3(true);
            if (newConfig.orientation != 2 && B3()) {
                m0.b(((p1) ((com.tencent.mm.plugin.multitask.l0) n0.c(com.tencent.mm.plugin.multitask.l0.class))).ma(), null, null, 3, null);
            }
        } else {
            G3(false);
            e eVar = this.f141773d;
            if (eVar != null && eVar.f()) {
                b4(this, false, false, false, false, false, true, false, false, 192, null);
            }
            if (!a3.q()) {
                m0.d(((p1) ((com.tencent.mm.plugin.multitask.l0) n0.c(com.tencent.mm.plugin.multitask.l0.class))).ma(), null, null, 3, null);
            }
        }
        i iVar = this.f141775f;
        if (iVar != null) {
            iVar.onConfigurationChanged(newConfig);
        }
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onConfigurationChanged, orientation: " + this.f141781o, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onCreateBefore", null);
        this.B = bundle;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onDestroy, isMultiTaskPanel:" + M3() + ", page:" + getActivity().getClass().getName(), null);
        i iVar = this.f141775f;
        if (iVar != null) {
            iVar.onDestroy();
        }
        dead();
        e eVar = this.f141773d;
        if (eVar != null) {
            synchronized (eVar.f278665m) {
                eVar.f278665m.remove(this);
            }
        }
        if (((i1) n0.c(i1.class)) != null) {
            i1.f141634w = null;
        }
        i1 i1Var = (i1) n0.c(i1.class);
        if (i1Var != null) {
            l.c(i1Var.f141647r);
            i1Var.f141647r = null;
        }
        DynamicBgContainer dynamicBgContainer = this.f141784r;
        if (dynamicBgContainer != null) {
            m2.j("MicroMsg.DynamicBgContainer.", "release", null);
            dynamicBgContainer.released = true;
            if (dynamicBgContainer.dynamicBgSurfaceView != null) {
                m2.j("MicroMsg.DynamicBgContainer.", "removed", null);
                dynamicBgContainer.removeView(dynamicBgContainer.dynamicBgSurfaceView);
                dynamicBgContainer.dynamicBgSurfaceView = null;
            }
        }
        this.f141786t.removeCallbacksAndMessages(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onPause, isMultiTaskPanel:%b", Boolean.valueOf(M3()));
        if (M3()) {
            i iVar = this.f141775f;
            if (iVar != null) {
                iVar.onPause();
            }
            g4(this, false, false, false, 6, null);
        }
        R3(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        o.g(permissions, "permissions");
        o.g(grantResults, "grantResults");
        i iVar = this.f141775f;
        if (iVar != null) {
            iVar.onRequestPermissionsResult(i16, permissions, grantResults);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onRestoreInstanceState", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        h hVarA;
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onResume, isMultiTaskPanel:" + M3() + ", page:" + getActivity().getClass().getName(), null);
        this.f141787u = true;
        if (M3()) {
            i iVar = this.f141775f;
            if (iVar != null) {
                iVar.onResume();
            }
            if ((this.f141775f != null) && !Q3()) {
                e4();
            }
            i iVar2 = this.f141775f;
            if (iVar2 != null && (hVarA = iVar2.a(0, "MultiTaskForMinusScreen")) != null) {
                e0 e0Var = (e0) hVarA;
                WxRecyclerAdapter wxRecyclerAdapter = e0Var.f343576t;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.v0();
                }
                WxRecyclerAdapter wxRecyclerAdapter2 = e0Var.f343576t;
                if (wxRecyclerAdapter2 != null) {
                    wxRecyclerAdapter2.w0();
                }
            }
            X3();
        } else {
            d4();
        }
        R3(true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onSaveInstanceState", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        i iVar;
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onStart, isMultiTaskPanel:%b", Boolean.valueOf(M3()));
        if (!M3() || (iVar = this.f141775f) == null) {
            return;
        }
        iVar.onStart();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        m2.j("MicroMsg.MultiTask.MultiTaskUIC", "onStop, isMultiTaskPanel:%b", Boolean.valueOf(M3()));
        this.f141787u = false;
        if (M3()) {
            i iVar = this.f141775f;
            if (iVar != null) {
                iVar.onStop();
            }
            g4(this, false, false, false, 6, null);
        }
    }
}
