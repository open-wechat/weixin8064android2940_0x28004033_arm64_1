package bd4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.u2;

/* loaded from: classes3.dex */
public abstract class y extends z0 {
    public boolean A;

    /* renamed from: w */
    public de5.c f14635w;

    /* renamed from: x */
    public boolean f14636x;

    /* renamed from: y */
    public di5.a f14637y;

    /* renamed from: z */
    public boolean f14638z;

    public static /* synthetic */ void y(y yVar, Context context, Intent intent, long j16, int i16, boolean z16, String str, boolean z17, int i17, int i18, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCard");
        }
        yVar.x(context, intent, j16, i16, z16, str, (i18 & 64) != 0 ? false : z17, (i18 & 128) != 0 ? 1 : i17);
    }

    public void A(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        m2.j("VoipFloatCardManager", "showRejectCard: " + toUser + " and " + ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa(), null);
        if (kotlin.jvm.internal.o.b(((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa(), toUser) || this.A) {
            super.s();
            return;
        }
        this.f14636x = true;
        int i16 = this.f14652h;
        long j16 = this.f14651g;
        HashMap map = new HashMap();
        map.put("view_id", "voip_banner_after_reject");
        map.put("voip_roomid", Integer.valueOf(i16));
        map.put("voip_roomKey", Long.valueOf(j16));
        map.put("voip_banner_after_reject_from", 1);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 26804);
        this.f14662r = 2;
        de5.c cVar = this.f14635w;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        s sVar = new s(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f14635w = t0Var.z(sVar, 2500L, false);
        if (this.f14661q == null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            z(context, toUser);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(a3.f181960a.getResources().getDimensionPixelSize(R.dimen.by), a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dj));
        View view = this.f14661q;
        if (view != null) {
            valueAnimatorOfInt.addUpdateListener(new w(view, this));
        }
        View view2 = this.f14649e;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.lsu) : null;
        View view3 = this.f14649e;
        WeImageView weImageView = view3 != null ? (WeImageView) view3.findViewById(R.id.gww) : null;
        View view4 = this.f14649e;
        View viewFindViewById2 = view4 != null ? view4.findViewById(R.id.mlr) : null;
        View view5 = this.f14649e;
        View viewFindViewById3 = view5 != null ? view5.findViewById(R.id.mlq) : null;
        View view6 = this.f14649e;
        if (view6 != null) {
            view6.setOnClickListener(new t(this, toUser));
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dp), a3.f181960a.getResources().getDimensionPixelSize(R.dimen.df));
        valueAnimatorOfInt2.addUpdateListener(new x(viewFindViewById));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new u(weImageView, viewFindViewById, viewFindViewById2, viewFindViewById3));
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(28, 0);
        valueAnimatorOfInt3.addUpdateListener(new v(weImageView));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.play(valueAnimatorOfInt).with(valueAnimatorOfInt2).with(valueAnimatorOfInt3).with(valueAnimatorOfFloat);
        animatorSet.start();
    }

    @Override // bd4.z0
    public void b(boolean z16, boolean z17, boolean z18) {
        if (z18 && this.f14662r == 3) {
            m2.j("VoipFloatCardManager", "dismiss card, current card is incoming card, skip", null);
            return;
        }
        if (this.f14635w == null) {
            super.b(z16, z17, z18);
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).lb(".ui.voip.VoipFloatView");
            this.f14662r = 0;
            if (this.f14636x) {
                int i16 = this.f14652h;
                long j16 = this.f14651g;
                HashMap map = new HashMap();
                map.put("view_id", "voip_banner_after_reject");
                map.put("voip_roomid", Integer.valueOf(i16));
                map.put("voip_roomKey", Long.valueOf(j16));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_unexp", map, 26804);
            }
        }
    }

    @Override // bd4.z0
    public int d() {
        return this.f14638z ? R.drawable.b3 : R.drawable.b0;
    }

    @Override // bd4.z0
    public int e() {
        return this.A ? R.layout.dci : R.layout.baq;
    }

    @Override // bd4.z0
    public int f() {
        return this.f14638z ? R.string.kc3 : this.A ? R.string.lgj : R.string.kc2;
    }

    @Override // bd4.z0
    public void k(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        int i16 = this.f14662r;
        if (i16 == 0) {
            m2.s("VoipFloatCardManager", "onAccept, cardType is null, ignore", null);
            return;
        }
        if (i16 != 3) {
            View view = this.f14649e;
            if (view != null) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                a aVar = new a(view, intent, this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(aVar, 200L, false);
            }
            b(false, false, false);
        }
    }

    @Override // bd4.z0
    public Animator n() {
        if (kotlin.jvm.internal.o.b(((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa(), this.f14655k)) {
            return super.n();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(this));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    @Override // bd4.z0
    public void o() {
        if (this.f14636x) {
            int i16 = this.f14652h;
            long j16 = this.f14651g;
            HashMap map = new HashMap();
            map.put("view_id", "voip_banner_after_reject");
            map.put("voip_roomid", Integer.valueOf(i16));
            map.put("voip_roomKey", Long.valueOf(j16));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_slide_up", map, 26804);
        }
        if (this.f14638z) {
            jd4.s.f279527a.a(this.f14651g, 2, 2);
        } else {
            jd4.s.f279527a.a(this.f14651g, 2, 1);
        }
        if (this.f14636x) {
            int i17 = this.f14652h;
            long j17 = this.f14651g;
            HashMap map2 = new HashMap();
            map2.put("view_id", "voip_banner_after_reject");
            map2.put("voip_roomid", Integer.valueOf(i17));
            map2.put("voip_roomKey", Long.valueOf(j17));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_slide_up", map2, 26804);
        }
    }

    @Override // bd4.z0
    public void p(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        int i16 = this.f14662r;
        if (i16 == 0) {
            m2.s("VoipFloatCardManager", "onFullscreen, cardType is null, ignore", null);
            return;
        }
        if (i16 == 3) {
            j();
            di5.a aVar = this.f14637y;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        b(true, false, false);
        View view = this.f14649e;
        rd5.u0 u0Var = rd5.t0.f344539d;
        c cVar = new c(view, intent, this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(cVar, 200L, false);
        if (this.f14638z) {
            jd4.s.f279527a.a(this.f14651g, 1, 2);
        } else {
            jd4.s.f279527a.a(this.f14651g, 1, 1);
        }
    }

    @Override // bd4.z0
    public void q() {
        if (this.f14662r == 3) {
            j();
        }
    }

    @Override // bd4.z0
    public void r() {
        if (this.f14638z) {
            jd4.s.f279527a.a(this.f14651g, 3, 2);
        } else {
            jd4.s.f279527a.a(this.f14651g, 3, 1);
        }
    }

    @Override // bd4.z0
    public void s() {
        if (kotlin.jvm.internal.o.b(((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa(), this.f14655k) || this.A) {
            super.s();
            return;
        }
        this.f14636x = true;
        int i16 = this.f14652h;
        long j16 = this.f14651g;
        HashMap map = new HashMap();
        map.put("view_id", "voip_banner_after_reject");
        map.put("voip_roomid", Integer.valueOf(i16));
        map.put("voip_roomKey", Long.valueOf(j16));
        map.put("voip_banner_after_reject_from", 1);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 26804);
        this.f14662r = 2;
        de5.c cVar = this.f14635w;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        d dVar = new d(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f14635w = t0Var.z(dVar, 2500L, false);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(a3.f181960a.getResources().getDimensionPixelSize(R.dimen.by), a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dj));
        View view = this.f14661q;
        if (view != null) {
            valueAnimatorOfInt.addUpdateListener(new h(view, this));
        }
        View view2 = this.f14649e;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.lsu) : null;
        View view3 = this.f14649e;
        WeImageView weImageView = view3 != null ? (WeImageView) view3.findViewById(R.id.gww) : null;
        View view4 = this.f14649e;
        View viewFindViewById2 = view4 != null ? view4.findViewById(R.id.mlr) : null;
        View view5 = this.f14649e;
        View viewFindViewById3 = view5 != null ? view5.findViewById(R.id.mlq) : null;
        View view6 = this.f14649e;
        if (view6 != null) {
            view6.setOnClickListener(new e(this));
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(a3.f181960a.getResources().getDimensionPixelSize(R.dimen.dp), a3.f181960a.getResources().getDimensionPixelSize(R.dimen.df));
        valueAnimatorOfInt2.addUpdateListener(new i(viewFindViewById));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new f(weImageView, viewFindViewById, viewFindViewById2, viewFindViewById3));
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(28, 0);
        valueAnimatorOfInt3.addUpdateListener(new g(weImageView));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.play(valueAnimatorOfInt).with(valueAnimatorOfInt2).with(valueAnimatorOfInt3).with(valueAnimatorOfFloat);
        animatorSet.start();
        r();
    }

    public void x(Context context, Intent intent, long j16, int i16, boolean z16, String toUser, boolean z17, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        de5.c cVar = this.f14635w;
        if (cVar != null || this.f14636x) {
            if (cVar != null) {
                cVar.cancel(false);
            }
            this.f14635w = null;
            z0.c(this, true, false, false, 2, null);
            this.f14636x = false;
        }
        this.f14662r = i17;
        jd4.s sVar = jd4.s.f279527a;
        int i18 = z16 ? 2 : 1;
        jd4.r rVar = jd4.s.f279529c;
        rVar.f279525d = 1;
        rVar.f279524c = i18;
        jd4.s.f279528b = System.currentTimeMillis();
        v(context, intent, j16, i16, toUser, z17);
        ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).hb(".ui.voip.VoipFloatView");
    }

    public void z(Context context, String toUser) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (this.f14649e != null) {
            return;
        }
        this.f14636x = true;
        de5.c cVar = this.f14635w;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        j jVar = new j(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f14635w = t0Var.z(jVar, 2500L, false);
        if (this.f14662r != 2) {
            z0.c(this, true, false, false, 6, null);
        }
        int i16 = this.f14652h;
        long j16 = this.f14651g;
        HashMap map = new HashMap();
        map.put("view_id", "voip_banner_after_reject");
        map.put("voip_roomid", Integer.valueOf(i16));
        map.put("voip_roomKey", Long.valueOf(j16));
        map.put("voip_banner_after_reject_from", 2);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("view_exp", map, 26804);
        this.f14662r = 2;
        this.f14651g = this.f14651g;
        this.f14655k = toUser;
        com.tencent.mm.app.x.INSTANCE.a(this.f14666v);
        if (this.f14645a == null) {
            kotlinx.coroutines.b0 b0VarA = u2.a(null, 1, null);
            this.f14647c = kotlinx.coroutines.y0.a(p1.f293216c.plus(b0VarA));
            this.f14645a = b0VarA;
        }
        if (this.f14648d == null) {
            m2.j("VoipFloatCardManager", "Load windowManager: " + getClass(), null);
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f14648d = new d0((WindowManager) systemService);
        }
        if (this.f14649e == null) {
            this.f14665u = new GestureDetector(context, this.f14664t);
            this.f14649e = LayoutInflater.from(context).inflate(R.layout.bar, (ViewGroup) null, false);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = eo.h.c(26) ? 2038 : 2002;
        layoutParams.flags = com.tencent.mm.plugin.appbrand.jsapi.share.c0.CTRL_INDEX;
        layoutParams.format = 1;
        layoutParams.packageName = context.getPackageName();
        layoutParams.gravity = 49;
        layoutParams.width = -1;
        layoutParams.height = -2;
        View view = this.f14649e;
        if (view != null) {
            ImageView imageView = (ImageView) view.findViewById(R.id.kfz);
            imageView.post(new m(this, imageView));
            w();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager", "showFinishCard", "(Landroid/content/Context;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager", "showFinishCard", "(Landroid/content/Context;Ljava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager", "showFinishCard", "(Landroid/content/Context;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager", "showFinishCard", "(Landroid/content/Context;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewManager viewManager = this.f14648d;
            if (viewManager != null) {
                viewManager.addView(view, layoutParams);
            }
            view.post(new q(this, view));
            view.setOnClickListener(new r(this, toUser));
        }
    }
}
