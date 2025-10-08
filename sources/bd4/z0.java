package bd4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.l2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;
import nt0.x1;
import r53.i3;
import rg0.j1;

/* loaded from: classes3.dex */
public abstract class z0 {

    /* renamed from: a */
    public q2 f14645a;

    /* renamed from: b */
    public boolean f14646b;

    /* renamed from: c */
    public volatile kotlinx.coroutines.x0 f14647c;

    /* renamed from: d */
    public ViewManager f14648d;

    /* renamed from: e */
    public View f14649e;

    /* renamed from: f */
    public Intent f14650f;

    /* renamed from: g */
    public long f14651g;

    /* renamed from: h */
    public int f14652h;

    /* renamed from: i */
    public c0 f14653i;

    /* renamed from: j */
    public Animator f14654j;

    /* renamed from: l */
    public boolean f14656l;

    /* renamed from: m */
    public int f14657m;

    /* renamed from: n */
    public int f14658n;

    /* renamed from: o */
    public float f14659o;

    /* renamed from: q */
    public View f14661q;

    /* renamed from: r */
    public int f14662r;

    /* renamed from: s */
    public boolean f14663s;

    /* renamed from: u */
    public GestureDetector f14665u;

    /* renamed from: k */
    public String f14655k = "";

    /* renamed from: p */
    public String f14660p = "";

    /* renamed from: t */
    public final GestureDetector.SimpleOnGestureListener f14664t = new j0(this);

    /* renamed from: v */
    public final l2 f14666v = new f0(this);

    public static /* synthetic */ void c(z0 z0Var, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissCard");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        if ((i16 & 4) != 0) {
            z18 = true;
        }
        z0Var.b(z16, z17, z18);
    }

    public String a() {
        o3 o3VarFa;
        d3 d3VarN;
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        i3 i3Var = (i3) j1.s(i3.class);
        String strH1 = (i3Var == null || (o3VarFa = ((u1) i3Var).fa()) == null || (d3VarN = o3VarFa.n(this.f14655k, true)) == null) ? null : d3VarN.h1();
        ((o53.a) u0Var).getClass();
        return x1.c(strH1) + this.f14660p + ',';
    }

    public void b(boolean z16, boolean z17, boolean z18) {
        m2.j("VoipBaseFloatCardManager", "dismissCard() called with: quickHide = " + z16 + ", releaseViewAndIntent = " + z17, null);
        com.tencent.mm.app.x.INSTANCE.p(this.f14666v);
        jd4.s sVar = jd4.s.f279527a;
        jd4.r rVar = jd4.s.f279529c;
        if (rVar.f279525d == 1) {
            rVar.f279522a = 1;
            rVar.f279526e = System.currentTimeMillis() - jd4.s.f279528b;
        }
        if (this.f14649e == null) {
            m2.j("VoipBaseFloatCardManager", "floatView is null: ".concat(getClass().getName()), null);
        }
        if (this.f14648d == null) {
            m2.j("VoipBaseFloatCardManager", "windowManager is null: ".concat(getClass().getName()), null);
        }
        View view = this.f14649e;
        if (view != null) {
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager", "dismissCard", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager", "dismissCard", "(ZZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ViewManager viewManager = this.f14648d;
                if (viewManager != null) {
                    viewManager.removeView(view);
                }
                jd4.r rVar2 = jd4.s.f279529c;
                if (rVar2.f279525d == 1) {
                    rVar2.f279523b = 1;
                }
                this.f14648d = null;
                if (z17) {
                    u(view);
                }
                this.f14646b = false;
            } else {
                if (this.f14663s) {
                    return;
                }
                Animator animator = this.f14654j;
                if (animator != null) {
                    animator.cancel();
                }
                Animator animatorN = n();
                animatorN.addListener(new g0(view, this, z17));
                animatorN.setDuration(200L);
                animatorN.start();
                this.f14663s = true;
                this.f14654j = animatorN;
            }
        }
        this.f14656l = false;
        c0 c0Var = this.f14653i;
        if (c0Var != null) {
            c0Var.b();
        }
        this.f14653i = null;
        this.f14647c = null;
        q2 q2Var = this.f14645a;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f14645a = null;
        this.f14655k = "";
    }

    public abstract int d();

    public int e() {
        return R.layout.bap;
    }

    public abstract int f();

    public final int g(float f16) {
        return this.f14658n + ((int) (f16 - this.f14659o));
    }

    public void h() {
        m2.j("VoipBaseFloatCardManager", "hideCard() called", null);
        c(this, true, false, false, 2, null);
    }

    public void i(Intent intent, String toUser) throws Resources.NotFoundException {
        TextView textView;
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        m2.j("VoipBaseFloatCardManager", "initView: ", null);
        View view = this.f14649e;
        if (view != null) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(toUser, true);
            String strH1 = d3VarN != null ? d3VarN.h1() : null;
            ((o53.a) u0Var).getClass();
            String strC = x1.c(strH1);
            this.f14655k = toUser;
            d3 d3VarN2 = ((u1) ((i3) j1.s(i3.class))).fa().n(toUser, true);
            this.f14661q = view.findViewById(R.id.g91);
            TextView textView2 = (TextView) view.findViewById(R.id.kg8);
            if (textView2 != null) {
                textView2.setText(strC);
            }
            String strA = vx0.g.a(d3VarN2);
            if (!TextUtils.isEmpty(strA) && (textView = (TextView) view.findViewById(R.id.kg8)) != null) {
                SpannableString spannableString = new SpannableString(strC + ' ' + strA);
                spannableString.setSpan(new ForegroundColorSpan(view.getResources().getColor(R.color.a0j)), strC.length() + 1, spannableString.length(), 33);
                textView.setText(spannableString);
            }
            ImageView imageView = (ImageView) view.findViewById(R.id.kfq);
            if (imageView == null) {
                return;
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, toUser);
            TextView textView3 = (TextView) view.findViewById(R.id.kg6);
            if (textView3 != null) {
                int iF = f();
                textView3.setText(iF);
                this.f14660p = textView3.getText().toString();
                if (this.f14653i == null) {
                    this.f14653i = new c0();
                }
                c0 c0Var = this.f14653i;
                if (c0Var != null) {
                    c0Var.b();
                }
                c0 c0Var2 = this.f14653i;
                if (c0Var2 != null) {
                    String string = view.getResources().getString(iF);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    c0Var2.a(textView3, string, 500);
                }
            }
            View viewFindViewById = view.findViewById(R.id.kg4);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new k0(this));
            }
            View viewFindViewById2 = view.findViewById(R.id.kfp);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackground(viewFindViewById2.getResources().getDrawable(d()));
                viewFindViewById2.setOnClickListener(new l0(this, intent));
            }
            ImageView imageView2 = (ImageView) view.findViewById(R.id.kfz);
            if (imageView2 == null) {
                return;
            }
            imageView2.post(new o0(this, imageView2, view));
            w();
            view.setOnTouchListener(new p0(this, view));
        }
    }

    public abstract boolean j();

    public abstract void k(Intent intent);

    public void l() {
    }

    public boolean m() {
        return false;
    }

    public Animator n() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -this.f14657m);
        valueAnimatorOfInt.addUpdateListener(new q0(this));
        return valueAnimatorOfInt;
    }

    public abstract void o();

    public abstract void p(Intent intent);

    public abstract void q();

    public abstract void r();

    public void s() {
        c(this, false, false, false, 3, null);
        r();
    }

    public boolean t() {
        return false;
    }

    public final void u(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("VoipBaseFloatCardManager", "releaseViewAndIntent: view: " + view + " floatView: " + this.f14649e, null);
        if (kotlin.jvm.internal.o.b(this.f14649e, view)) {
            this.f14650f = null;
            this.f14649e = null;
            this.f14661q = null;
        }
    }

    public final void v(Context context, Intent intent, long j16, int i16, String toUser, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        m2.j("VoipBaseFloatCardManager", "showCard() called with: context = " + context + ", intent = " + intent + ", roomKey = " + j16 + ", toUser = " + toUser + ", quickShow = " + z16 + " and roomId=" + i16, null);
        this.f14646b = true;
        this.f14651g = j16;
        this.f14652h = i16;
        com.tencent.mm.app.x.INSTANCE.a(this.f14666v);
        if (this.f14645a == null) {
            kotlinx.coroutines.b0 b0VarA = u2.a(null, 1, null);
            this.f14647c = kotlinx.coroutines.y0.a(p1.f293216c.plus(b0VarA));
            this.f14645a = b0VarA;
        }
        if (this.f14648d == null) {
            m2.j("VoipBaseFloatCardManager", "Load windowManager:".concat(getClass().getName()), null);
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f14648d = new d0((WindowManager) systemService);
        }
        if (this.f14649e == null) {
            this.f14665u = new GestureDetector(context, this.f14664t);
            this.f14649e = LayoutInflater.from(context).inflate(e(), (ViewGroup) null, false);
        }
        this.f14650f = intent;
        i(intent, toUser);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = eo.h.c(26) ? 2038 : 2002;
        layoutParams.flags = 2621992;
        layoutParams.format = -3;
        layoutParams.packageName = context.getPackageName();
        layoutParams.gravity = 49;
        layoutParams.width = -1;
        layoutParams.height = -2;
        View view = this.f14649e;
        if (view != null) {
            if (z16) {
                ViewManager viewManager = this.f14648d;
                if (viewManager != null) {
                    viewManager.addView(view, layoutParams);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager", "showCard", "(Landroid/content/Context;Landroid/content/Intent;JILjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager", "showCard", "(Landroid/content/Context;Landroid/content/Intent;JILjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewManager viewManager2 = this.f14648d;
            if (viewManager2 != null) {
                viewManager2.addView(view, layoutParams);
            }
            view.post(new v0(this, view));
        }
    }

    public final void w() {
        View view;
        if ((this.f14655k.length() == 0) || (view = this.f14649e) == null) {
            return;
        }
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String str = this.f14655k;
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        view.post(new y0(this, com.tencent.mm.modelavatar.g.b(str, false, 0, null), view, (ImageView) view.findViewById(R.id.kfz), view.findViewById(R.id.kfs)));
    }
}
