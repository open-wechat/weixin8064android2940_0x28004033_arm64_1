package com.tencent.mm.plugin.ball.view;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.i;
import com.tencent.mm.plugin.ball.service.s;
import com.tencent.mm.plugin.ball.ui.d;
import com.tencent.mm.plugin.ball.ui.e;
import com.tencent.mm.plugin.ball.ui.n;
import com.tencent.mm.plugin.ball.view.FloatBackgroundView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import fi1.f;
import fi1.g;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArraySet;
import ji1.c0;
import ji1.w;
import ki1.k2;
import ki1.p1;
import ki1.q1;
import ki1.r1;
import ki1.s1;
import ki1.v1;
import ki1.x1;
import ki1.y1;
import u3.j;
import vt.i0;
import wh1.b;
import wt.e0;
import xh1.y;
import xh1.z;
import zh1.b0;

/* loaded from: classes13.dex */
public class FloatMenuView extends RelativeLayout implements b0 {
    public static final /* synthetic */ int I = 0;
    public String A;
    public Vibrator B;
    public View C;
    public int D;
    public boolean E;
    public volatile boolean F;
    public ResultReceiver G;
    public boolean H;

    /* renamed from: d */
    public int f88166d;

    /* renamed from: e */
    public int f88167e;

    /* renamed from: f */
    public RecyclerView f88168f;

    /* renamed from: g */
    public b f88169g;

    /* renamed from: h */
    public LinearLayoutManager f88170h;

    /* renamed from: i */
    public FloatBackgroundView f88171i;

    /* renamed from: m */
    public FloatBallView f88172m;

    /* renamed from: n */
    public int f88173n;

    /* renamed from: o */
    public int f88174o;

    /* renamed from: p */
    public List f88175p;

    /* renamed from: q */
    public final Set f88176q;

    /* renamed from: r */
    public g f88177r;

    /* renamed from: s */
    public LayoutAnimationController f88178s;

    /* renamed from: t */
    public LayoutAnimationController f88179t;

    /* renamed from: u */
    public LayoutAnimationController f88180u;

    /* renamed from: v */
    public LayoutAnimationController f88181v;

    /* renamed from: w */
    public int f88182w;

    /* renamed from: x */
    public int f88183x;

    /* renamed from: y */
    public boolean f88184y;

    /* renamed from: z */
    public boolean f88185z;

    public FloatMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(FloatMenuView floatMenuView, boolean z16) {
        Bundle bundle;
        if (floatMenuView.G != null) {
            if (z16) {
                bundle = null;
            } else {
                bundle = new Bundle();
                bundle.putBoolean("can_add_float_ball_when_hide", floatMenuView.H);
                floatMenuView.H = false;
            }
            floatMenuView.G.send(z16 ? 1 : 2, bundle);
        }
    }

    public static void b(FloatMenuView floatMenuView, BallInfo ballInfo, int i16) {
        Iterator it = ((CopyOnWriteArraySet) floatMenuView.f88176q).iterator();
        while (it.hasNext()) {
            ((d) ((f) it.next())).b(ballInfo, i16);
        }
        Boolean bool = w.f280213a;
        if (ballInfo.H == 2) {
            s.E0().L0(ballInfo);
        }
    }

    @Override // zh1.b0
    public void D(List list, BallInfo ballInfo) {
        Vector vector;
        List listH = w.h(w.e(list));
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        while (true) {
            Vector vector2 = (Vector) listH;
            if (i16 >= vector2.size()) {
                break;
            }
            BallInfo ballInfo2 = (BallInfo) vector2.get(i16);
            sb6.append(ballInfo2.f87637g);
            sb6.append(ballInfo2.f87634d);
            sb6.append(ballInfo2.f87645r);
            sb6.append(ballInfo2.f87648u);
            sb6.append(ballInfo2.f87651x);
            sb6.append(ballInfo2.f87653z);
            sb6.append(ballInfo2.H);
            sb6.append(ballInfo2.f87642o.f87657d);
            sb6.append(ballInfo2.I);
            sb6.append(ballInfo2.f87633J);
            sb6.append(ballInfo2.A);
            sb6.append("|");
            i16++;
        }
        String strA = z2.a(sb6.toString());
        if (x8.D0(strA, this.A)) {
            m2.j("MicroMsg.FloatMenuView", "FloatMenuView ignore refresh", null);
            return;
        }
        this.A = strA;
        this.f88175p = listH;
        Collections.reverse(listH);
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(w.a(this.f88175p) ? this.f88175p.size() : 0);
        m2.j("MicroMsg.FloatMenuView", "menuBallInfoList, size:%s", objArr);
        b bVar = this.f88169g;
        bVar.f392012h = this.f88175p;
        bVar.notifyDataSetChanged();
        if (w.b(list, ballInfo)) {
            m2.j("MicroMsg.FloatBallUtil", "filterBallInfoListForFloatMenu, single ball info true", null);
            vector = new Vector();
        } else if (w.a(list)) {
            Vector vector3 = new Vector();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BallInfo ballInfo3 = (BallInfo) it.next();
                if (!ballInfo3.f87633J) {
                    vector3.add(ballInfo3);
                }
            }
            vector = vector3;
        } else {
            vector = new Vector();
        }
        if (w.a(vector)) {
            j(this.f88166d, this.f88167e);
        } else {
            c(null);
        }
    }

    public void c(AnimatorListenerAdapter animatorListenerAdapter) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(animatorListenerAdapter);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/ball/view/FloatMenuView", "com/tencent/mm/plugin/ball/view/FloatMenuView", "hide", "(Landroid/animation/AnimatorListenerAdapter;)V", this, array);
        if (getVisibility() == 8) {
            m2.j("MicroMsg.FloatMenuView", "float menu already hide", null);
            a.h(this, "com/tencent/mm/plugin/ball/view/FloatMenuView", "com/tencent/mm/plugin/ball/view/FloatMenuView", "hide", "(Landroid/animation/AnimatorListenerAdapter;)V");
            return;
        }
        final boolean z16 = false;
        m2.m("MicroMsg.FloatMenuView", "hideFloatMenuView", new Object[0]);
        i.d(2);
        if (this.f88184y) {
            this.f88168f.setLayoutAnimation(this.f88179t);
        } else {
            this.f88168f.setLayoutAnimation(this.f88181v);
        }
        this.f88168f.startLayoutAnimation();
        FloatBackgroundView floatBackgroundView = this.f88171i;
        if (floatBackgroundView != null && !floatBackgroundView.getF88024f()) {
            z16 = true;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ki1.o1$$b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i16 = FloatMenuView.I;
                FloatMenuView floatMenuView = this.f289842d;
                floatMenuView.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                floatMenuView.setAlpha(fFloatValue);
                FloatBackgroundView floatBackgroundView2 = floatMenuView.f88171i;
                if (floatBackgroundView2 == null || !z16 || floatBackgroundView2.f88023e) {
                    return;
                }
                floatBackgroundView2.setAlpha(fFloatValue);
            }
        });
        valueAnimatorOfFloat.addListener(new y(this, animatorListenerAdapter));
        valueAnimatorOfFloat.addListener(new y1(this, z16));
        valueAnimatorOfFloat.start();
        a.h(this, "com/tencent/mm/plugin/ball/view/FloatMenuView", "com/tencent/mm/plugin/ball/view/FloatMenuView", "hide", "(Landroid/animation/AnimatorListenerAdapter;)V");
    }

    public final void d() {
        Iterator it = ((CopyOnWriteArraySet) this.f88176q).iterator();
        while (it.hasNext()) {
            d dVar = (d) ((f) it.next());
            dVar.getClass();
            a.a("com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuBackPressed", "()V", dVar);
            m2.j("MicroMsg.FloatBallContainer", "onFloatMenuBackPressed", null);
            n nVar = dVar.f87866a;
            nVar.f87911m.a(5);
            nVar.i();
            a.h(dVar, "com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuBackPressed", "()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if ((keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 3 && keyEvent.getKeyCode() != 82) || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        d();
        return true;
    }

    public final void e(MotionEvent motionEvent) {
        View viewJ0 = this.f88168f.j0(motionEvent.getRawX() - this.f88168f.getLeft(), motionEvent.getRawY() - this.f88168f.getTop());
        if (viewJ0 != null) {
            f(this.f88168f.t0(viewJ0), viewJ0);
        } else {
            f(-1, null);
        }
    }

    public final void f(int i16, View view) {
        if (i16 == -1) {
            g(this.C);
        } else if (i16 != this.D) {
            g(this.C);
            if (view != null) {
                view.clearAnimation();
                if ((view.getTag() instanceof BallInfo) && !((BallInfo) view.getTag()).I) {
                    view.animate().scaleX(1.1f).scaleY(1.1f).setDuration(100L).start();
                    Vibrator vibrator = this.B;
                    if (vibrator != null) {
                        vibrator.vibrate(10L);
                    }
                }
            }
        }
        this.D = i16;
        this.C = view;
    }

    public final void g(View view) {
        if (view != null) {
            view.clearAnimation();
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        }
    }

    public void h(AnimatorListenerAdapter animatorListenerAdapter) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(animatorListenerAdapter);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/ball/view/FloatMenuView", "com/tencent/mm/plugin/ball/view/FloatMenuView", "show", "(Landroid/animation/AnimatorListenerAdapter;)V", this, array);
        i(animatorListenerAdapter, null);
        a.h(this, "com/tencent/mm/plugin/ball/view/FloatMenuView", "com/tencent/mm/plugin/ball/view/FloatMenuView", "show", "(Landroid/animation/AnimatorListenerAdapter;)V");
    }

    public void i(AnimatorListenerAdapter animatorListenerAdapter, ResultReceiver resultReceiver) {
        if (getVisibility() == 0) {
            m2.j("MicroMsg.FloatMenuView", "float menu already show", null);
            return;
        }
        this.G = resultReceiver;
        i.d(1);
        setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ki1.o1$$c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i16 = FloatMenuView.I;
                FloatMenuView floatMenuView = this.f289844d;
                floatMenuView.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                floatMenuView.setAlpha(fFloatValue);
                FloatBackgroundView floatBackgroundView = floatMenuView.f88171i;
                if (floatBackgroundView == null || floatBackgroundView.f88023e) {
                    return;
                }
                floatBackgroundView.setAlpha(fFloatValue);
            }
        });
        valueAnimatorOfFloat.addListener(new z(this, animatorListenerAdapter));
        valueAnimatorOfFloat.addListener(new x1(this));
        valueAnimatorOfFloat.start();
        if (this.f88184y) {
            this.f88168f.setLayoutAnimation(this.f88178s);
        } else {
            this.f88168f.setLayoutAnimation(this.f88180u);
        }
        this.f88168f.startLayoutAnimation();
        if (w.a(this.f88175p)) {
            Iterator it = ((Vector) this.f88175p).iterator();
            while (it.hasNext()) {
                BallInfo ballInfo = (BallInfo) it.next();
                Iterator it5 = ((CopyOnWriteArraySet) this.f88176q).iterator();
                while (it5.hasNext()) {
                    ((d) ((f) it5.next())).f87866a.f87900b.w0(ballInfo);
                }
            }
        }
    }

    public final void j(int i16, int i17) {
        this.f88166d = i16;
        this.f88167e = i17;
        if (this.f88168f == null) {
            return;
        }
        if (getVisibility() == 0) {
            m2.j("MicroMsg.FloatMenuView", "updateMenuContentView, ignore when visible", null);
            return;
        }
        this.F = false;
        int i18 = this.f88183x;
        if (i18 == 0) {
            i18 = c0.f280150b;
        }
        int size = w.a(this.f88175p) ? ((Vector) this.f88175p).size() * this.f88182w : 0;
        int i19 = this.f88166d;
        int i26 = this.f88167e;
        Context context = a3.f181960a;
        Point point = new Point(is4.a.B(context), is4.a.k(context));
        int i27 = point.x / 2;
        int i28 = point.y / 2;
        int i29 = i26 + (i18 / 2);
        ji1.b0 b0Var = ji1.b0.TOP_LEFT;
        ji1.b0 b0Var2 = ji1.b0.BOTTOM_LEFT;
        ji1.b0 b0Var3 = (i19 > i27 || i29 > i28) ? i19 <= i27 ? b0Var2 : i29 <= i28 ? ji1.b0.TOP_RIGHT : ji1.b0.BOTTOM_RIGHT : b0Var;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iK = is4.a.k(a3.f181960a);
        int i36 = c0.f280149a;
        int i37 = iK - i36;
        int i38 = this.f88167e;
        int i39 = i18 + i38;
        if (i39 + size > i37) {
            int i46 = i38 - size;
            if (i46 >= c0.f280169u) {
                this.F = i46 < i36;
                if (i46 >= i36) {
                    i36 = i46;
                }
                if (b0Var3 == b0Var || b0Var3 == b0Var2) {
                    layoutParams.setMargins(0, 0, 0, 0);
                    layoutParams.leftMargin = 0;
                    layoutParams.topMargin = i36;
                    layoutParams.addRule(9);
                    this.f88178s.setOrder(1);
                } else {
                    layoutParams.setMargins(0, 0, 0, 0);
                    layoutParams.rightMargin = 0;
                    layoutParams.topMargin = i36;
                    layoutParams.addRule(11);
                    this.f88180u.setOrder(1);
                }
                this.f88170h.S(true);
                this.f88168f.setLayoutManager(this.f88170h);
            } else {
                int i47 = i37 - size;
                this.F = i47 < i36;
                if (i47 >= i36) {
                    i36 = i47;
                }
                if (b0Var3 == b0Var || b0Var3 == b0Var2) {
                    layoutParams.setMargins(0, 0, 0, 0);
                    layoutParams.leftMargin = 0;
                    layoutParams.topMargin = i36;
                    layoutParams.addRule(9);
                    this.f88178s.setOrder(0);
                } else {
                    layoutParams.setMargins(0, 0, 0, 0);
                    layoutParams.rightMargin = 0;
                    layoutParams.topMargin = i36;
                    layoutParams.addRule(11);
                    this.f88180u.setOrder(0);
                }
                this.f88170h.S(false);
                this.f88168f.setLayoutManager(this.f88170h);
            }
        } else {
            if (b0Var3 == b0Var || b0Var3 == b0Var2) {
                layoutParams.setMargins(0, 0, 0, 0);
                layoutParams.leftMargin = 0;
                layoutParams.topMargin = i39;
                layoutParams.addRule(9);
                this.f88178s.setOrder(0);
            } else {
                layoutParams.setMargins(0, 0, 0, 0);
                layoutParams.rightMargin = 0;
                layoutParams.topMargin = i39;
                layoutParams.addRule(11);
                this.f88180u.setOrder(0);
            }
            this.f88170h.S(false);
            this.f88168f.setLayoutManager(this.f88170h);
        }
        m2.j("MicroMsg.FloatMenuView", "updateMenuContentView, anchorView:[%s, %s], margins:[%s, %s, %s, %s], enableScroll:%b", Integer.valueOf(this.f88166d), Integer.valueOf(this.f88167e), Integer.valueOf(layoutParams.leftMargin), Integer.valueOf(layoutParams.topMargin), Integer.valueOf(layoutParams.rightMargin), Integer.valueOf(layoutParams.bottomMargin), Boolean.valueOf(this.F));
        this.f88168f.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        int i16 = configuration.orientation;
        Iterator it = ((CopyOnWriteArraySet) this.f88176q).iterator();
        while (it.hasNext()) {
            n.a(((d) ((f) it.next())).f87866a, i16);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        g gVar = this.f88177r;
        if (gVar != null) {
            n nVar = ((e) gVar).f87871a;
            nVar.f87902d.getMeasuredHeight();
            if (nVar.f87902d.getMeasuredHeight() != nVar.f87906h) {
                int measuredHeight = nVar.f87902d.getMeasuredHeight();
                nVar.f87906h = measuredHeight;
                nVar.f87900b.g(measuredHeight);
            }
        }
    }

    public void setCanAddFloatBallWhenHide(boolean z16) {
        this.H = z16;
    }

    public void setForceShowFloatMenu(boolean z16) {
        this.E = z16;
    }

    public void setInLongPressMode(boolean z16) {
        this.f88185z = z16;
        b bVar = this.f88169g;
        bVar.f392011g = z16;
        bVar.notifyDataSetChanged();
    }

    public void setMenuOffsetY(int i16) {
        m2.j("MicroMsg.FloatMenuView", "setMenuOffsetY: %s", Integer.valueOf(i16));
        this.f88183x = i16;
    }

    public void setOnMeasuredListener(g gVar) {
        this.f88177r = gVar;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 8) {
            m2.j("MicroMsg.FloatMenuView", "setVisibility, updateMenuContentView when GONE", null);
            j(this.f88166d, this.f88167e);
            setForceShowFloatMenu(false);
        }
    }

    public FloatMenuView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f88176q = new CopyOnWriteArraySet();
        this.f88177r = null;
        this.f88183x = 0;
        this.D = -1;
        this.E = false;
        this.F = false;
        this.G = null;
        this.H = false;
        p1 p1Var = new p1(this);
        View.inflate(context, R.layout.boa, this);
        int i17 = ((i0) ((e0) n0.c(e0.class))).fa() ? R.color.a9e : R.color.qu;
        Object obj = j.f369215a;
        setBackgroundColor(u3.f.a(context, i17));
        setOnClickListener(new q1(this));
        setOnTouchListener(new View.OnTouchListener() { // from class: ki1.o1$$a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i18 = FloatMenuView.I;
                FloatMenuView floatMenuView = this.f289841d;
                floatMenuView.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                arrayList.add(motionEvent);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/ball/view/FloatMenuView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", floatMenuView, array);
                if (motionEvent.getAction() == 1) {
                    floatMenuView.f88173n = (int) motionEvent.getRawX();
                    floatMenuView.f88174o = (int) motionEvent.getRawY();
                }
                ie0.a.i(false, floatMenuView, "com/tencent/mm/plugin/ball/view/FloatMenuView", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
        });
        this.B = (Vibrator) context.getSystemService("vibrator");
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.jg9);
        this.f88168f = recyclerView;
        recyclerView.setOverScrollMode(2);
        setClipChildren(false);
        this.f88168f.setClipChildren(false);
        b bVar = new b(context);
        this.f88169g = bVar;
        bVar.f392015n = true;
        v1 v1Var = new v1(this);
        k2 k2Var = new k2();
        k2Var.f7809c = 200L;
        k2Var.f7810d = 200L;
        k2Var.f7812f = 200L;
        k2Var.f7811e = 160L;
        k2Var.f289799s = v1Var;
        b bVar2 = this.f88169g;
        bVar2.f392016o = v1Var;
        bVar2.f392014m = p1Var;
        k2Var.f289800t = p1Var;
        this.f88168f.setItemAnimator(k2Var);
        b bVar3 = this.f88169g;
        bVar3.f392013i = new r1(this);
        this.f88168f.setAdapter(bVar3);
        s1 s1Var = new s1(this, context);
        this.f88170h = s1Var;
        s1Var.Q(1);
        this.f88168f.setLayoutManager(this.f88170h);
        this.f88182w = is4.a.f(context, R.dimen.a17) + is4.a.f(context, R.dimen.a1m) + is4.a.f(context, R.dimen.a1k);
        this.f88178s = AnimationUtils.loadLayoutAnimation(context, R.anim.bs);
        this.f88180u = AnimationUtils.loadLayoutAnimation(context, R.anim.bt);
        this.f88179t = AnimationUtils.loadLayoutAnimation(context, R.anim.bq);
        this.f88181v = AnimationUtils.loadLayoutAnimation(context, R.anim.br);
    }
}
