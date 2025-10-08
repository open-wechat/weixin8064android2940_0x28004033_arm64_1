package com.tencent.mm.plugin.taskbar.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetMainTabUnReadCountEvent;
import com.tencent.mm.autogen.events.UpdateMainActionBarViewEvent;
import com.tencent.mm.dynamicbackground.view.GradientColorBackgroundView;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.ui.bg.DynamicBgContainer;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.kd;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dl.gg;
import dl.xz;
import dz0.a8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.i9;
import wq4.al2;
import wq4.jp1;
import wq4.qu1;

/* loaded from: classes9.dex */
public class TaskBarContainer extends RelativeLayout implements View.OnTouchListener, s {
    public static final /* synthetic */ int N = 0;
    public View A;
    public boolean B;
    public TextView C;
    public MMFragmentActivity D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public boolean f162595J;
    public final boolean K;
    public Runnable L;
    public final IListener M;

    /* renamed from: d */
    public z f162596d;

    /* renamed from: e */
    public TaskBarView f162597e;

    /* renamed from: f */
    public DynamicBgContainer f162598f;

    /* renamed from: g */
    public GradientColorBackgroundView f162599g;

    /* renamed from: h */
    public final Rect f162600h;

    /* renamed from: i */
    public LinearLayout f162601i;

    /* renamed from: m */
    public ViewGroup f162602m;

    /* renamed from: n */
    public View f162603n;

    /* renamed from: o */
    public View f162604o;

    /* renamed from: p */
    public View f162605p;

    /* renamed from: q */
    public TextView f162606q;

    /* renamed from: r */
    public WeImageView f162607r;

    /* renamed from: s */
    public WeImageView f162608s;

    /* renamed from: t */
    public WeImageView f162609t;

    /* renamed from: u */
    public WeImageView f162610u;

    /* renamed from: v */
    public View f162611v;

    /* renamed from: w */
    public View f162612w;

    /* renamed from: x */
    public int f162613x;

    /* renamed from: y */
    public TaskBarBottomView f162614y;

    /* renamed from: z */
    public AppBrandDesktopContainerView f162615z;

    /* renamed from: com.tencent.mm.plugin.taskbar.ui.TaskBarContainer$1 */
    public class AnonymousClass1 extends IListener<UpdateMainActionBarViewEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1600912022;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            UpdateMainActionBarViewEvent updateMainActionBarViewEvent = (UpdateMainActionBarViewEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateMainActionBarView updateField: %d", Integer.valueOf(updateMainActionBarViewEvent.f52260g.f214610a));
            TaskBarContainer.a(TaskBarContainer.this, updateMainActionBarViewEvent);
            return false;
        }
    }

    public TaskBarContainer(Context context) {
        super(context);
        this.f162600h = new Rect();
        this.f162613x = nk.h(getContext());
        this.B = false;
        this.E = true;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.f162595J = true;
        this.K = com.tencent.mm.sdk.platformtools.k2.j();
        this.L = null;
        this.M = new IListener<UpdateMainActionBarViewEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarContainer.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -1600912022;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateMainActionBarViewEvent updateMainActionBarViewEvent = (UpdateMainActionBarViewEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateMainActionBarView updateField: %d", Integer.valueOf(updateMainActionBarViewEvent.f52260g.f214610a));
                TaskBarContainer.a(TaskBarContainer.this, updateMainActionBarViewEvent);
                return false;
            }
        };
        c(context);
    }

    public static void a(TaskBarContainer taskBarContainer, UpdateMainActionBarViewEvent updateMainActionBarViewEvent) {
        taskBarContainer.getClass();
        xz xzVar = updateMainActionBarViewEvent.f52260g;
        int i16 = xzVar.f214610a;
        if (i16 == 1) {
            taskBarContainer.setActionBarTitle(xzVar.f214611b);
            return;
        }
        if (i16 == 2) {
            View view = taskBarContainer.f162611v;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateActionBarIconTips", "(Lcom/tencent/mm/autogen/events/UpdateMainActionBarViewEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateActionBarIconTips", "(Lcom/tencent/mm/autogen/events/UpdateMainActionBarViewEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = taskBarContainer.f162612w;
            if (view2 != null) {
                int i17 = updateMainActionBarViewEvent.f52260g.f214612c ? 0 : 8;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateActionBarIconTips", "(Lcom/tencent/mm/autogen/events/UpdateMainActionBarViewEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateActionBarIconTips", "(Lcom/tencent/mm/autogen/events/UpdateMainActionBarViewEvent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    private void setActionBarTitle(String str) {
        if (rg0.j1.a() && this.f162606q != null) {
            this.f162606q.setText(((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(getContext(), str, is4.a.h(getContext(), R.dimen.k)));
            float f16 = is4.a.f(getContext(), R.dimen.b) * is4.a.m(getContext());
            if (this.f162606q.getTextSize() != f16) {
                this.f162606q.setTextSize(0, f16);
            }
            oj.o0(this.f162606q.getPaint(), 0.8f);
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Pa(this.f162606q, tf1.a.a(), s44.c.PLANET, s44.d.OUTLINED);
        }
    }

    public final void b() {
        if (rg0.j1.a()) {
            boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
            View view = this.A;
            int i16 = zIsTeenMode ? 8 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "checkShowSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "checkShowSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.A.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarContainer$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i17 = TaskBarContainer.N;
                    TaskBarContainer taskBarContainer = this.f162616d;
                    taskBarContainer.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", taskBarContainer, array);
                    if (taskBarContainer.f162597e != null) {
                        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_weapp_mainframe_search_style, 0) == 1;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "isSupportSearchStyle:%b", Boolean.valueOf(z16));
                        if (!z16) {
                            taskBarContainer.f162597e.q1();
                        } else if (!taskBarContainer.B) {
                            taskBarContainer.B = true;
                            View view3 = taskBarContainer.A;
                            float x16 = view3.getX();
                            float y16 = view3.getY();
                            float scaleX = view3.getScaleX();
                            float scaleY = view3.getScaleY();
                            float translationX = view3.getTranslationX();
                            float translationY = view3.getTranslationY();
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view3.getLayoutParams();
                            int width = ((RelativeLayout) view3.getParent()).getWidth() - (layoutParams.rightMargin * 2);
                            int i18 = layoutParams.width;
                            ArrayList arrayList3 = new ArrayList();
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 1.35f);
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view3.getWidth(), width);
                            arrayList3.add(objectAnimatorOfFloat);
                            arrayList3.add(valueAnimatorOfInt);
                            valueAnimatorOfInt.addUpdateListener(new q0(taskBarContainer, width, view3));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(arrayList3);
                            animatorSet.setDuration(300L);
                            animatorSet.addListener(new s0(taskBarContainer, view3, scaleX, scaleY, x16, y16, translationX, translationY, i18));
                            animatorSet.start();
                            arrayList3.clear();
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            arrayList3.add(ObjectAnimator.ofFloat(taskBarContainer.C, "alpha", 1.0f, 0.0f));
                            animatorSet2.playTogether(arrayList3);
                            animatorSet2.setDuration(300L);
                            animatorSet2.start();
                        }
                    }
                    ie0.a.h(taskBarContainer, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
    }

    public final void c(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "HeaderContainer init", null);
        setImportantForAccessibility(2);
        this.I = is4.a.f(context, R.dimen.m_);
        int i16 = getResources().getConfiguration().orientation;
        setBackground(null);
        a44.c.f977a.a();
        View viewA = kd.f195872c.a("LayoutsForLauncherUI").a(LayoutInflater.from(context), R.layout.cxv, null, false);
        LinearLayout linearLayout = (LinearLayout) viewA.findViewById(R.id.wn);
        this.f162601i = linearLayout;
        ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = this.f162613x;
        this.f162602m = (ViewGroup) viewA.findViewById(R.id.a0i);
        this.A = viewA.findViewById(R.id.md5);
        this.C = (TextView) viewA.findViewById(R.id.wp);
        b();
        this.f162615z = (AppBrandDesktopContainerView) viewA.findViewById(R.id.cvn);
        FrameLayout frameLayout = (FrameLayout) viewA.findViewById(R.id.wk);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cxw, (ViewGroup) null);
        this.f162604o = viewInflate;
        this.f162605p = viewInflate.findViewById(R.id.cg7);
        frameLayout.addView(this.f162604o, -1, -1);
        TextView textView = (TextView) this.f162604o.findViewById(android.R.id.text1);
        this.f162606q = textView;
        textView.setVisibility(0);
        this.f162607r = (WeImageView) this.f162604o.findViewById(R.id.meb);
        this.f162608s = (WeImageView) this.f162604o.findViewById(R.id.plus_icon);
        this.f162610u = (WeImageView) this.f162604o.findViewById(R.id.h0y);
        this.f162611v = this.f162604o.findViewById(R.id.med);
        this.f162612w = this.f162604o.findViewById(R.id.ky_);
        this.f162614y = (TaskBarBottomView) this.f162604o.findViewById(R.id.wi);
        WeImageView weImageView = (WeImageView) this.f162604o.findViewById(R.id.actionbar_up_indicator_btn);
        this.f162609t = weImageView;
        weImageView.setImageResource(((com.tencent.mm.plugin.multitask.p1) ((com.tencent.mm.plugin.multitask.l0) bv4.n0.c(com.tencent.mm.plugin.multitask.l0.class))).da() ? R.raw.icons_multi_task_star_line_regular : R.raw.icons_outlined_multitask);
        this.f162607r.setOnClickListener(new n0(this));
        this.f162608s.setOnClickListener(new o0(this));
        d();
        TaskBarView taskBarView = (TaskBarView) viewA.findViewById(R.id.wq);
        this.f162597e = taskBarView;
        taskBarView.setHeaderContainer(this);
        this.f162597e.setId(R.id.wq);
        addView(viewA, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void d() {
        LinearLayout linearLayout;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "initViewScale measuredWidth: %d", Integer.valueOf(getMeasuredWidth()));
        if (this.f162595J && (linearLayout = this.f162601i) != null) {
            linearLayout.setScaleX(0.6f);
            this.f162601i.setScaleY(0.6f);
        }
    }

    public void e(boolean z16) {
        TaskBarView taskBarView = this.f162597e;
        if (taskBarView != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "notifyMultiWindowModeChanged: %b, old: %b", Boolean.valueOf(z16), Boolean.valueOf(taskBarView.G2));
            if (taskBarView.G2 != z16) {
                taskBarView.G2 = z16;
            }
        }
        DynamicBgContainer.setIsInMultiWindowMode(z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    public void f(boolean z16) throws Throwable {
        o2 o2Var;
        boolean z17;
        MultiTaskInfo multiTaskInfo;
        long j16;
        String objectNonceId;
        jp1 liveInfo;
        List list;
        MultiTaskInfo next;
        a2 a2Var;
        List list2;
        o2 o2Var2;
        TaskBarView taskBarView = this.f162597e;
        taskBarView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "onStartPull isStart:%b", Boolean.valueOf(z16));
        if (!z16) {
            taskBarView.f162632o2 = false;
            return;
        }
        int i16 = 1;
        taskBarView.f162632o2 = true;
        o2 o2Var3 = taskBarView.W1;
        o2Var3.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onStartToPull", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((rd5.t0) rd5.t0.f344539d).p(new h2(o2Var3));
        synchronized (o2Var3) {
            try {
                c44.k kVarA = o2Var3.a(4);
                if (kVarA == null || (list2 = kVarA.f19558c) == null) {
                    o2Var = o2Var3;
                    z17 = false;
                } else {
                    int size = list2.size();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_taskbar_recent_timeout, 3600L) * 1000;
                    Iterator it = list2.iterator();
                    LinkedList linkedList = new LinkedList();
                    while (it.hasNext()) {
                        try {
                            MultiTaskInfo multiTaskInfo2 = (MultiTaskInfo) it.next();
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append("item[");
                            sb6.append(multiTaskInfo2.E0().getString(i16));
                            sb6.append(", ");
                            sb6.append(multiTaskInfo2.field_id);
                            sb6.append("] time:");
                            o2Var2 = o2Var3;
                            try {
                                sb6.append(multiTaskInfo2.field_updateTime);
                                sb6.append(" now:");
                                sb6.append(jCurrentTimeMillis2);
                                sb6.append(" limit:");
                                sb6.append(jBa);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", sb6.toString(), null);
                                if (jCurrentTimeMillis2 - multiTaskInfo2.field_updateTime > jBa) {
                                    linkedList.add(multiTaskInfo2);
                                    it.remove();
                                }
                                o2Var3 = o2Var2;
                                i16 = 1;
                            } catch (Throwable th6) {
                                th = th6;
                                o2Var = o2Var2;
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            o2Var2 = o2Var3;
                            o2Var = o2Var2;
                            throw th;
                        }
                    }
                    o2Var2 = o2Var3;
                    o2Var = o2Var2;
                    try {
                        ((rd5.t0) rd5.t0.f344539d).p(new l2(linkedList, o2Var));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "remove Timeout Data done " + size + ' ' + list2.size(), null);
                        z17 = size != list2.size();
                    } catch (Throwable th8) {
                        th = th8;
                        throw th;
                    }
                }
                if (z17 && (a2Var = o2Var.f162751a) != null) {
                    TaskBarView taskBarView2 = (TaskBarView) a2Var;
                    int iIndexOf = taskBarView2.Y1.indexOf(4);
                    if (iIndexOf != -1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "do reloadOtherData", null);
                        long j17 = taskBarView2.D0() ? 200L : 0L;
                        if (taskBarView2.W1.a(4).f19558c.isEmpty()) {
                            taskBarView2.u1();
                            taskBarView2.postDelayed(new t1(taskBarView2, iIndexOf), j17);
                        } else {
                            taskBarView2.postDelayed(new u1(taskBarView2, iIndexOf), j17);
                        }
                    }
                }
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                c44.k kVarA2 = o2Var.a(4);
                if (kVarA2 == null || (list = kVarA2.f19558c) == null) {
                    multiTaskInfo = null;
                } else {
                    Iterator it5 = list.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (((MultiTaskInfo) next).field_type == 21) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    multiTaskInfo = next;
                }
                if (multiTaskInfo != null) {
                    qu1 qu1Var = new qu1();
                    try {
                        qu1Var.parseFrom(multiTaskInfo.field_data);
                        if (((FinderObject) qu1Var.getCustom(7)) != null) {
                            FinderObject finderObject = (FinderObject) qu1Var.getCustom(7);
                            kotlin.jvm.internal.o.d(finderObject);
                            map.put(Long.valueOf(finderObject.getId()), multiTaskInfo);
                            FinderObject finderObject2 = (FinderObject) qu1Var.getCustom(7);
                            if (((finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? 2 : liveInfo.getInteger(2)) != 2) {
                                FinderObject finderObject3 = (FinderObject) qu1Var.getCustom(7);
                                kotlin.jvm.internal.o.d(finderObject3);
                                map2.put(Long.valueOf(finderObject3.getId()), qu1Var);
                            }
                        }
                    } catch (Throwable unused) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TaskBarViewPresenter", "FinderLiveMultiTaskData parse failed", null);
                    }
                }
                if (map2.isEmpty()) {
                    j16 = jCurrentTimeMillis;
                } else {
                    long jCurrentTimeMillis3 = System.currentTimeMillis() / 1000;
                    j16 = jCurrentTimeMillis;
                    if (jCurrentTimeMillis3 - o2Var.f162767q <= o2Var.f162768r) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "not check because of interval: " + o2Var.f162768r + " last:" + o2Var.f162767q, null);
                    } else {
                        o2Var.f162767q = jCurrentTimeMillis3;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "start check live status", null);
                        bv4.m mVarC = bv4.n0.c(s00.x0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        Collection collectionValues = map2.values();
                        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                        Collection<qu1> collection = collectionValues;
                        ArrayList arrayList = new ArrayList(ph5.d0.q(collection, 10));
                        for (qu1 qu1Var2 : collection) {
                            FinderObject finderObject4 = (FinderObject) qu1Var2.getCustom(7);
                            Long lValueOf = Long.valueOf(finderObject4 != null ? finderObject4.getId() : 0L);
                            FinderObject finderObject5 = (FinderObject) qu1Var2.getCustom(7);
                            if (finderObject5 == null || (objectNonceId = finderObject5.getObjectNonceId()) == null) {
                                objectNonceId = "";
                            }
                            arrayList.add(new Pair(lValueOf, objectNonceId));
                        }
                        List listT0 = ph5.n0.T0(arrayList);
                        e2 e2Var = new e2(o2Var, map2, map);
                        Object obj = o2Var.f162751a;
                        Context context = obj instanceof Context ? (Context) obj : null;
                        al2 al2VarAa = context != null ? ((a8) ((i9) bv4.n0.c(i9.class))).aa(context) : null;
                        ArrayList arrayList2 = (ArrayList) listT0;
                        if (arrayList2.isEmpty()) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderLiveFeatureService", "batchGetLiveInfo: finderObject list is null!", null);
                        } else {
                            ArrayList arrayList3 = new ArrayList(ph5.d0.q(listT0, 10));
                            Iterator it6 = arrayList2.iterator();
                            while (it6.hasNext()) {
                                Pair pair = (Pair) it6.next();
                                arrayList3.add(new oh5.l(pair.first, pair.second));
                            }
                            g32.q qVar = new g32.q(arrayList3, 1, 0, null, null, al2VarAa, 28, null);
                            qVar.f338752p = false;
                            ah0.v.S(qVar.j(), new com.tencent.mm.feature.finder.live.a2(e2Var));
                        }
                    }
                }
                if (!o2Var.f162769s) {
                    ((rd5.t0) rd5.t0.f344539d).A("TaskBarReloadData");
                    o2Var.b(true, 0L);
                    a2 a2Var2 = o2Var.f162751a;
                    if (a2Var2 != null) {
                        TaskBarView taskBarView3 = (TaskBarView) a2Var2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "forceReloadData", null);
                        Runnable runnable = taskBarView3.S2;
                        taskBarView3.removeCallbacks(runnable);
                        taskBarView3.post(runnable);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "onStartToPull done " + (System.currentTimeMillis() - j16), null);
            } catch (Throwable th9) {
                th = th9;
                o2Var = o2Var3;
            }
        }
    }

    public void g() {
        WindowInsets rootWindowInsets;
        MMFragmentActivity mMFragmentActivity = this.D;
        if (mMFragmentActivity == null) {
            return;
        }
        Pair pair = new Pair(0, 0);
        if (mMFragmentActivity != null && x3.e()) {
            try {
                int rotation = mMFragmentActivity.getWindowManager().getDefaultDisplay().getRotation();
                if (rotation != 0 && rotation != 2) {
                    if (Build.VERSION.SDK_INT < 28 || (rootWindowInsets = mMFragmentActivity.getWindow().getDecorView().getRootWindowInsets()) == null || rootWindowInsets.getDisplayCutout() == null) {
                        int iP = oj.p(mMFragmentActivity);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarUIUtils", "getLeftRightSafeInsets from statusbar %d %d", Integer.valueOf(iP), Integer.valueOf(rotation));
                        pair = rotation == 1 ? new Pair(Integer.valueOf(iP), 0) : new Pair(0, Integer.valueOf(iP));
                    } else {
                        DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarUIUtils", "getLeftRightSafeInsets from insets %d %d", Integer.valueOf(displayCutout.getSafeInsetLeft()), Integer.valueOf(displayCutout.getSafeInsetRight()));
                        pair = new Pair(Integer.valueOf(displayCutout.getSafeInsetLeft()), Integer.valueOf(displayCutout.getSafeInsetRight()));
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TaskBarUIUtils", "getSafeInsetsFailed", e16);
            }
        }
        ((FrameLayout.LayoutParams) this.f162605p.getLayoutParams()).setMargins(((Integer) pair.first).intValue(), 0, ((Integer) pair.second).intValue(), 0);
        this.f162604o.requestLayout();
        View view = this.f162604o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateActionBarSafeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateActionBarSafeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public int getAnimationScrollOffset() {
        return this.f162596d.Q;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.s
    public Rect getBackUpFooterRect() {
        return this.f162600h;
    }

    public DynamicBgContainer getBackgroundGLSurfaceContainer() {
        return this.f162598f;
    }

    public View getBackgroundGLSurfaceView() {
        return this.f162598f.getDynamicBgSurfaceView();
    }

    public View getBackgroundGradientView() {
        return this.f162599g;
    }

    public AppBrandDesktopContainerView getDesktopContainerView() {
        return this.f162615z;
    }

    public int getExtraBottomHeight() {
        return this.H;
    }

    public LinearLayout getRootLayout() {
        return this.f162601i;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.s
    public t getTaskBarView() {
        return this.f162597e;
    }

    public int getViewHeight() {
        return this.G;
    }

    public final void h() throws Resources.NotFoundException {
        View view;
        if (this.f162606q == null || (view = this.f162603n) == null) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateFakeActionBarLeftMargin location x: %d, y: %d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        if (this.D.isInMultiWindowMode()) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f162606q.getLayoutParams();
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.p);
            layoutParams.leftMargin = dimensionPixelSize;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateFakeActionBarLeftMargin leftMargin: %d", Integer.valueOf(dimensionPixelSize));
            if (this.f162606q.getParent() != null) {
                this.f162606q.getParent().requestLayout();
            }
            View view2 = this.f162604o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateFakeActionBarLeftMargin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "updateFakeActionBarLeftMargin", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "desktopContainer onAttachedToWindow", null);
        IListener iListener = this.M;
        if (iListener != null) {
            iListener.alive();
        }
        GetMainTabUnReadCountEvent getMainTabUnReadCountEvent = new GetMainTabUnReadCountEvent();
        getMainTabUnReadCountEvent.e();
        gg ggVar = getMainTabUnReadCountEvent.f51751g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateUnReadCount unReadCount: %d", Integer.valueOf(ggVar.f212924a));
        String string = getContext().getResources().getString(R.string.wp);
        if (ggVar.f212924a > 0) {
            if (!this.K) {
                string = string + " ";
            }
            string = string + "(" + ggVar.f212924a + ")";
        }
        setActionBarTitle(string);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "desktopContainer onDetachedFromWindow", null);
        IListener iListener = this.M;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        int iMakeMeasureSpec;
        int i18 = getResources().getConfiguration().orientation;
        int i19 = getResources().getConfiguration().orientation;
        if (this.E) {
            int measuredHeight = ((((ViewGroup) getParent()).getMeasuredHeight() - 0) - this.H) - this.I;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            this.G = measuredHeight;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
        }
        super.onMeasure(i16, iMakeMeasureSpec);
        if (getMeasuredWidth() != this.F) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "onMeasure width new: %d, old: %d", Integer.valueOf(getMeasuredWidth()), Integer.valueOf(this.F));
            this.F = getMeasuredWidth();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "initViewPivot getMeasuredWidth: %d", Integer.valueOf(getMeasuredWidth()));
            this.f162601i.setPivotX(getMeasuredWidth() / 2.0f);
            this.f162601i.setPivotY(nk.a(getContext()));
            d();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (this.f162596d != null && (motionEvent.getAction() == 0 || motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.f162596d.onTouch(view, motionEvent);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/taskbar/ui/TaskBarContainer", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.s
    public void setActionBar(View view) throws Resources.NotFoundException {
        this.f162603n = view;
        h();
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.s
    public void setActivity(MMFragmentActivity mMFragmentActivity) {
        this.D = mMFragmentActivity;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.s
    public void setAnimController(r rVar) {
        z zVar = (z) rVar;
        this.f162596d = zVar;
        TaskBarView taskBarView = this.f162597e;
        if (taskBarView == null || zVar == null) {
            return;
        }
        LinkedList linkedList = (LinkedList) zVar.f162863n;
        if (linkedList.contains(taskBarView)) {
            return;
        }
        linkedList.add(taskBarView);
    }

    public void setDynamicBackgroundView(View view) {
        DynamicBgContainer dynamicBgContainer = (DynamicBgContainer) view;
        GradientColorBackgroundView gradientColorBackgroundView = this.f162599g;
        this.f162598f = dynamicBgContainer;
        this.f162599g = gradientColorBackgroundView;
        z zVar = this.f162596d;
        if (zVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "setBackgroundView", null);
            zVar.f162865p = dynamicBgContainer;
            zVar.f162874t = gradientColorBackgroundView;
            dynamicBgContainer.setGradientBgView(gradientColorBackgroundView);
        }
    }

    public void setExtraBottomHeight(int i16) {
        this.H = i16;
    }

    public void setFixedHeight(boolean z16) {
        this.E = z16;
    }

    @Override // com.tencent.mm.plugin.taskbar.ui.s
    public void setFoldBanner(View view) {
        z zVar = this.f162596d;
        if (zVar != null) {
            zVar.f162876u = view;
        }
    }

    public TaskBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f162600h = new Rect();
        this.f162613x = nk.h(getContext());
        this.B = false;
        this.E = true;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.f162595J = true;
        this.K = com.tencent.mm.sdk.platformtools.k2.j();
        this.L = null;
        this.M = new IListener<UpdateMainActionBarViewEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarContainer.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -1600912022;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateMainActionBarViewEvent updateMainActionBarViewEvent = (UpdateMainActionBarViewEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateMainActionBarView updateField: %d", Integer.valueOf(updateMainActionBarViewEvent.f52260g.f214610a));
                TaskBarContainer.a(TaskBarContainer.this, updateMainActionBarViewEvent);
                return false;
            }
        };
        c(context);
    }

    public TaskBarContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f162600h = new Rect();
        this.f162613x = nk.h(getContext());
        this.B = false;
        this.E = true;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.f162595J = true;
        this.K = com.tencent.mm.sdk.platformtools.k2.j();
        this.L = null;
        this.M = new IListener<UpdateMainActionBarViewEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarContainer.1
            public AnonymousClass1(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = -1600912022;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                UpdateMainActionBarViewEvent updateMainActionBarViewEvent = (UpdateMainActionBarViewEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopContainer", "updateMainActionBarView updateField: %d", Integer.valueOf(updateMainActionBarViewEvent.f52260g.f214610a));
                TaskBarContainer.a(TaskBarContainer.this, updateMainActionBarViewEvent);
                return false;
            }
        };
        c(context);
    }
}
