package com.tencent.mm.plugin.taskbar.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EnableMainBottomTabSwitchEvent;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView;
import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.plugin.taskbar.api.GyroView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.FrostedContentView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.t3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class z implements AbsListView.OnScrollListener, View.OnTouchListener, r {
    public boolean A1;
    public View B1;
    public View C1;
    public FrostedContentView D1;
    public final boolean M;
    public int U;
    public final ae1.a V;
    public Runnable X;
    public boolean Z;

    /* renamed from: d, reason: collision with root package name */
    public final Context f162855d;

    /* renamed from: e, reason: collision with root package name */
    public final ListView f162856e;

    /* renamed from: f, reason: collision with root package name */
    public final TaskBarContainer f162857f;

    /* renamed from: i, reason: collision with root package name */
    public final Vibrator f162860i;

    /* renamed from: m, reason: collision with root package name */
    public int f162862m;

    /* renamed from: o, reason: collision with root package name */
    public y34.a f162864o;

    /* renamed from: p, reason: collision with root package name */
    public DynamicBgContainer f162865p;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f162867p1;

    /* renamed from: q, reason: collision with root package name */
    public View f162868q;

    /* renamed from: t, reason: collision with root package name */
    public View f162874t;

    /* renamed from: u, reason: collision with root package name */
    public View f162876u;

    /* renamed from: w1, reason: collision with root package name */
    public GyroView f162881w1;

    /* renamed from: x1, reason: collision with root package name */
    public View f162884x1;

    /* renamed from: y0, reason: collision with root package name */
    public Runnable f162886y0;

    /* renamed from: y1, reason: collision with root package name */
    public AppBrandDesktopContainerView f162887y1;

    /* renamed from: z1, reason: collision with root package name */
    public boolean f162889z1;

    /* renamed from: g, reason: collision with root package name */
    public int f162858g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f162859h = 0;

    /* renamed from: n, reason: collision with root package name */
    public final List f162863n = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public boolean f162870r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f162872s = false;

    /* renamed from: v, reason: collision with root package name */
    public int f162878v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f162880w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f162882x = 0;

    /* renamed from: y, reason: collision with root package name */
    public Runnable f162885y = null;

    /* renamed from: z, reason: collision with root package name */
    public Runnable f162888z = null;
    public Runnable A = null;
    public de5.b B = null;
    public de5.b C = null;
    public boolean D = false;
    public boolean E = false;
    public boolean F = true;
    public boolean G = false;
    public boolean H = false;
    public int I = 0;

    /* renamed from: J, reason: collision with root package name */
    public boolean f162854J = false;
    public boolean K = true;
    public boolean L = true;
    public boolean N = false;
    public boolean P = false;
    public int Q = 0;
    public int R = 0;
    public int S = 0;
    public int T = 0;
    public boolean W = false;
    public boolean Y = true;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f162866p0 = false;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f162883x0 = false;

    /* renamed from: l1, reason: collision with root package name */
    public int f162861l1 = 0;

    /* renamed from: q1, reason: collision with root package name */
    public final PointF f162869q1 = new PointF();

    /* renamed from: r1, reason: collision with root package name */
    public final PointF f162871r1 = new PointF();

    /* renamed from: s1, reason: collision with root package name */
    public boolean f162873s1 = false;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f162875t1 = false;

    /* renamed from: u1, reason: collision with root package name */
    public final Runnable f162877u1 = new i0(this);

    /* renamed from: v1, reason: collision with root package name */
    public boolean f162879v1 = true;

    public z(Context context, ListView listView, TaskBarContainer taskBarContainer) {
        this.U = 0;
        this.Z = true;
        this.f162889z1 = true;
        this.A1 = false;
        this.f162855d = context;
        this.f162856e = listView;
        this.f162857f = taskBarContainer;
        this.f162860i = (Vibrator) context.getSystemService("vibrator");
        this.f162862m = nk.a(context) + nk.h(context);
        boolean zPost = listView.post(new d0(this));
        x34.j0.a();
        boolean zB = x34.j0.b();
        this.M = zB;
        this.Z = !(1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_appbrand_guide_jump_launch_page_and_auto_pull, 1));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "init AppBrandDesktopAnimController isEnableDynamicBackground: %b mScrollOffset:%s ret:%s checkCloseHeaderWhenScrollingByAnim:%b", Boolean.valueOf(zB), Integer.valueOf(this.f162862m), Boolean.valueOf(zPost), Boolean.valueOf(this.Z));
        this.A1 = true;
        this.f162889z1 = true;
        GyroView gyroView = this.f162881w1;
        if (gyroView != null) {
            gyroView.a(0.0f, l());
            this.f162881w1.setTranslationY(0.0f);
        }
        c();
        this.U = context.getResources().getColor(R.color.f35330a);
        this.V = new ae1.a(context.getResources().getColor(R.color.FG_0), gk.a(context.getResources().getColor(R.color.BW_100_Alpha_0_8), 60));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r6) {
        /*
            r5 = this;
            boolean r0 = r5.g()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "MicroMsg.TaskBarAnimController"
            java.lang.String r2 = "closeHeader isVisibleHeader: %b, reason: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            java.lang.Runnable r0 = r5.A
            android.widget.ListView r1 = r5.f162856e
            if (r0 == 0) goto L22
            if (r1 == 0) goto L22
            r1.removeCallbacks(r0)
        L22:
            r0 = 11
            r2 = 1
            r3 = 0
            com.tencent.mm.plugin.taskbar.ui.TaskBarContainer r4 = r5.f162857f
            if (r6 != r0) goto L39
            com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView r0 = r4.f162615z
            boolean r0 = r0.b()
            if (r0 == 0) goto L3c
            com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView r0 = r4.f162615z
            r0.a()
            r0 = r2
            goto L3d
        L39:
            r4.getClass()
        L3c:
            r0 = r3
        L3d:
            if (r0 == 0) goto L40
            return
        L40:
            r5.H = r2
            r5.f162873s1 = r3
            r5.m(r3)
            boolean r0 = r5.g()
            if (r0 != 0) goto L51
            r5.j(r3)
            return
        L51:
            r5.f162866p0 = r2
            java.lang.Runnable r0 = r5.f162886y0
            r1.removeCallbacks(r0)
            com.tencent.mm.plugin.taskbar.ui.g0 r0 = new com.tencent.mm.plugin.taskbar.ui.g0
            r0.<init>(r5, r6)
            r5.f162886y0 = r0
            r1.post(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.z.a(int):void");
    }

    public void b(long j16, int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "closeHeader delay: %d, type: %d fast:%s", Long.valueOf(j16), Integer.valueOf(i16), Boolean.valueOf(z16));
        Runnable runnable = this.f162888z;
        ListView listView = this.f162856e;
        if (runnable != null) {
            listView.removeCallbacks(runnable);
        }
        h0 h0Var = new h0(this, z16, i16);
        this.f162888z = h0Var;
        listView.postDelayed(h0Var, j16);
    }

    public final void c() {
        Context context = this.f162855d;
        try {
            this.f162878v = (int) (context.getResources().getDisplayMetrics().heightPixels * 0.2f);
            int iB = is4.a.b(context, 16);
            this.f162880w = iB;
            int i16 = this.f162878v;
            if (i16 < iB) {
                this.f162880w = 0;
            }
            this.f162882x = i16;
            this.S = is4.a.b(context, 100);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "configAnim mStartAlphaAnimDisFromBottom: %d, mAlphaAnimationDistance: %d, mGyroViewAnimateAlphaDistance: %d", Integer.valueOf(this.f162878v), Integer.valueOf(this.f162882x), Integer.valueOf(this.S));
        } catch (Exception unused) {
        }
    }

    public void d(boolean z16) {
        this.f162857f.f162597e.getClass();
        if (z16 != this.f162879v1) {
            vs4.c.a();
            this.f162879v1 = z16;
            EnableMainBottomTabSwitchEvent enableMainBottomTabSwitchEvent = new EnableMainBottomTabSwitchEvent();
            enableMainBottomTabSwitchEvent.f51455g.f214332a = z16;
            enableMainBottomTabSwitchEvent.e();
        }
    }

    public final int e() {
        TaskBarContainer taskBarContainer = this.f162857f;
        if (taskBarContainer.getMeasuredHeight() == 0) {
            return 0;
        }
        return taskBarContainer.getBottom() - this.f162862m;
    }

    public final void f() {
        boolean zG = g();
        boolean z16 = this.M;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "virbg: hideBackgroundView isEnableDynamicBackground: %b isHeaderVisible: %b", Boolean.valueOf(z16), Boolean.valueOf(zG));
        if ((this.F && zG) || !z16 || this.f162870r) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "virbg: hideBackgroundView SurfaceView onPause and set GONE", null);
        this.f162865p.b(((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).ga(this.f162855d));
        this.f162870r = true;
    }

    public boolean g() {
        TaskBarContainer taskBarContainer = this.f162857f;
        taskBarContainer.getBottom();
        ListView listView = this.f162856e;
        listView.getFirstVisiblePosition();
        return taskBarContainer.getBottom() >= this.f162862m + 10 && listView.getFirstVisiblePosition() == 0;
    }

    public final boolean h() {
        PointF pointF = this.f162871r1;
        float f16 = pointF.y;
        PointF pointF2 = this.f162869q1;
        return Math.abs(f16 - pointF2.y) <= 5.0f || pointF.y <= pointF2.y;
    }

    public void i(boolean z16, boolean z17, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "notifyCallback isOpen: %b, isDrag: %b, reason: %d", Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i16));
        if (z16) {
            this.I = 0;
            this.N = true;
            View view = this.f162874t;
            if (view != null && view.getVisibility() == 0) {
                this.f162874t.invalidate();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onOpenHeader isToClose: %b, isEnableDynamicBackgroud: %b", Boolean.valueOf(this.H), Boolean.valueOf(this.M));
            View view2 = this.B1;
            if (view2 != null) {
                if (this.H) {
                    if (view2 != null) {
                        this.H = true;
                        view2.setTranslationY(0.0f);
                    }
                } else if (g()) {
                    this.B1.animate().translationY(this.B1.getHeight()).setDuration(260L).setListener(new j0(this)).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.mm.plugin.taskbar.ui.z$$a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            t3 t3Var = t3.f196665a;
                            z zVar = this.f162890d;
                            if (!t3Var.a(zVar.f162855d) || zVar.D1 == null) {
                                return;
                            }
                            zVar.D1.setBottomBlurAreaHeight((int) (zVar.B1.getHeight() - zVar.B1.getTranslationY()));
                            zVar.D1.invalidate();
                        }
                    }).start();
                    this.W = true;
                    Runnable runnable = this.X;
                    ListView listView = this.f162856e;
                    if (runnable != null) {
                        listView.removeCallbacks(runnable);
                    }
                    k0 k0Var = new k0(this);
                    this.X = k0Var;
                    listView.postDelayed(k0Var, 500L);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onOpen header not visible", null);
                    this.B1.setTranslationY(0.0f);
                }
            }
            int i18 = this.f162861l1;
            if ((i18 & 2) != 0) {
                return;
            } else {
                this.f162861l1 = (i18 | 2) & (-5);
            }
        } else {
            j(z17);
            int i19 = this.f162861l1;
            if ((i19 & 4) != 0) {
                return;
            } else {
                this.f162861l1 = (i19 | 4) & (-3);
            }
        }
        for (q qVar : this.f162863n) {
            if (z16) {
                if (z17) {
                    qVar.c();
                } else {
                    qVar.k();
                }
            } else if (z17) {
                qVar.v(i16);
            } else {
                qVar.n(i16, i17);
            }
        }
    }

    public void j(boolean z16) {
        this.N = false;
        GyroView gyroView = this.f162881w1;
        if (gyroView != null) {
            gyroView.a(0.0f, l());
            this.f162881w1.setTranslationY(0.0f);
        }
        Runnable runnable = this.f162885y;
        if (runnable != null) {
            x3.l(runnable);
        }
        if (this.F) {
            m0 m0Var = new m0(this);
            this.f162885y = m0Var;
            x3.i(m0Var, 500L);
        } else {
            f();
        }
        View view = this.B1;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "onClose", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "onClose", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.B1.animate().translationY(0.0f).setDuration(this.B1.getTranslationY() == 0.0f ? 130L : 260L).setListener(new l0(this)).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.mm.plugin.taskbar.ui.z$$b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                t3 t3Var = t3.f196665a;
                z zVar = this.f162891d;
                if (!t3Var.a(zVar.f162855d) || zVar.D1 == null) {
                    return;
                }
                zVar.D1.setBottomBlurAreaHeight((int) (zVar.B1.getHeight() - zVar.B1.getTranslationY()));
                zVar.D1.invalidate();
            }
        }).start();
        this.W = true;
        Runnable runnable2 = this.X;
        ListView listView = this.f162856e;
        if (runnable2 != null) {
            listView.removeCallbacks(runnable2);
        }
        k0 k0Var = new k0(this);
        this.X = k0Var;
        listView.postDelayed(k0Var, 500L);
    }

    public void k(boolean z16, long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "openHeader allowOpenWhenHeaderHide: %b, delayTime: %d, animDurationTime: %d", Boolean.valueOf(z16), Long.valueOf(j16), Integer.valueOf(i16));
        Runnable runnable = this.A;
        ListView listView = this.f162856e;
        if (runnable != null && listView != null) {
            listView.removeCallbacks(runnable);
        }
        f0 f0Var = new f0(this, z16, i16);
        if (j16 <= 0) {
            f0Var.run();
        } else {
            this.A = f0Var;
            listView.postDelayed(f0Var, j16);
        }
    }

    public int l() {
        if (this.f162858g == 0) {
            this.f162858g = (int) (this.f162857f.getHeight() * 0.2f);
        }
        return this.f162858g;
    }

    public final void m(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "setActionBarVisible: %d", Integer.valueOf(i16));
        View view = this.C1;
        if (view == null || view.getVisibility() == i16) {
            return;
        }
        View view2 = this.C1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "setActionBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "setActionBarVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void n(MotionEvent motionEvent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "setActionDownEvent %d, x: %f, y: %f", Integer.valueOf(motionEvent.getAction()), Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
        Runnable runnable = this.f162886y0;
        ListView listView = this.f162856e;
        listView.removeCallbacks(runnable);
        listView.removeCallbacks(this.f162888z);
        Runnable runnable2 = this.A;
        if (runnable2 != null) {
            listView.removeCallbacks(runnable2);
        }
        this.f162869q1.set(motionEvent.getRawX(), motionEvent.getRawY());
        this.f162883x0 = false;
        this.W = false;
        this.f162873s1 = true;
    }

    public final void o(float f16, int i16, int i17) {
        TaskBarBottomView taskBarBottomView;
        int i18 = (i16 & 16777215) | (((int) (255.0f * f16)) << 24);
        y34.a aVar = this.f162864o;
        if (aVar != null) {
            aVar.a(f16, i18, i17);
        }
        TaskBarContainer taskBarContainer = this.f162857f;
        if (taskBarContainer == null || (taskBarBottomView = taskBarContainer.f162614y) == null) {
            return;
        }
        taskBarBottomView.setDrawColor(i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x03d9  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScroll(android.widget.AbsListView r36, int r37, int r38, int r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.z.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onScrollStateChanged scrollState: %d, isMoveUp: %b", Integer.valueOf(i16), Boolean.valueOf(h()));
        this.f162872s = true;
        if (i16 == 0 || i16 == -1) {
            this.P = false;
            if (this.f162866p0 && i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "isScrollingByAnim True!!!", null);
                this.f162866p0 = false;
                ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            }
            int iE = e() - 60;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "checkOpen moveUp:%b offset:%d openLimit:%d", Boolean.valueOf(h()), Integer.valueOf(iE), Integer.valueOf(l()));
            TaskBarContainer taskBarContainer = this.f162857f;
            if ((taskBarContainer == null || taskBarContainer.getBottom() > 0) && !h() && iE > l()) {
                k(false, 0L, 600);
            } else if (h() && i16 == -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onScrollStateChanged closeHeader", null);
                a(4);
            } else if (i16 == -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onScrollStateChanged closeHeader auto", null);
                a(0);
                this.G = true;
            }
        } else if (i16 == 2) {
            this.f162867p1 = true;
            this.P = true;
        } else if (i16 == 1) {
            this.f162867p1 = false;
            this.L = true;
            this.P = true;
            if (h()) {
                this.f162867p1 = false;
                this.I = 4;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            n(motionEvent);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.f162873s1 = false;
            this.f162871r1.set(motionEvent.getRawX(), motionEvent.getRawY());
            TaskBarContainer taskBarContainer = this.f162857f;
            if (taskBarContainer != null && taskBarContainer.getBackUpFooterRect().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && h()) {
                if (this.I == 0) {
                    this.I = 12;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onTouch ActionUp reason: %d", Integer.valueOf(this.I));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "onTouch ActionUp", null);
            onScrollStateChanged(this.f162856e, -1);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/taskbar/ui/TaskBarAnimController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }

    public final void p(float f16) {
        int iA = this.V.a(1.0f - f16);
        y34.a aVar = this.f162864o;
        if (aVar != null) {
            aVar.c(f16, iA, iA);
        }
        TaskBarContainer taskBarContainer = this.f162857f;
        if (taskBarContainer != null) {
            TextView textView = taskBarContainer.f162606q;
            if (textView != null) {
                textView.setTextColor(iA);
            }
            WeImageView weImageView = taskBarContainer.f162607r;
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.actionbar_icon_dark_search);
                taskBarContainer.f162607r.setIconColor(iA);
            }
            WeImageView weImageView2 = taskBarContainer.f162608s;
            if (weImageView2 != null) {
                weImageView2.setImageResource(R.raw.icons_outlined_add2);
                taskBarContainer.f162608s.setIconColor(iA);
            }
            WeImageView weImageView3 = taskBarContainer.f162610u;
            if (weImageView3 != null) {
                weImageView3.setVisibility(taskBarContainer.f162597e.W1.f162752b ? 0 : 8);
            }
            WeImageView weImageView4 = taskBarContainer.f162609t;
            if (weImageView4 != null) {
                weImageView4.setIconColor(iA);
                View view = taskBarContainer.f162603n;
                if (view != null) {
                    View viewFindViewById = view.findViewById(R.id.actionbar_up_indicator_btn);
                    if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                        taskBarContainer.f162609t.setVisibility(4);
                    } else {
                        taskBarContainer.f162609t.setVisibility(0);
                    }
                }
            }
        }
    }

    public final void q(float f16) {
        int color = (this.f162855d.getResources().getColor(R.color.f35330a) & 16777215) | (((int) (255.0f * f16)) << 24);
        int i16 = f16 < 1.0f ? 0 : color;
        ListView listView = this.f162856e;
        if (listView != null) {
            listView.setBackgroundColor(color);
        }
        View view = this.f162868q;
        if (view != null) {
            view.setBackgroundColor(i16);
        }
    }
}
