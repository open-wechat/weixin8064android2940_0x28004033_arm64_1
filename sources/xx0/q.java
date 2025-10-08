package xx0;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.y9;
import ht4.o0;
import mx0.b0;
import mx0.i0;
import mx0.u;
import nx0.g0;
import ox0.c1;
import ox0.i2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes7.dex */
public final class q extends c implements o0 {

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup f428194h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f428195i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f428196m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f428197n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f428198o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f428199p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f428200q;

    /* renamed from: r, reason: collision with root package name */
    public u f428201r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Activity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f428174d = context;
        View viewFindViewById = context.findViewById(R.id.c_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f428194h = viewGroup;
        viewGroup.setVisibility(0);
        View viewFindViewById2 = context.findViewById(R.id.c_w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = context.findViewById(R.id.c_5);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f428195i = textView;
        View viewFindViewById4 = context.findViewById(R.id.c_3);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById4;
        this.f428196m = textView2;
        View viewFindViewById5 = context.findViewById(R.id.f40426bz2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = context.findViewById(R.id.f41888hr4);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById6;
        this.f428197n = imageView;
        View viewFindViewById7 = context.findViewById(R.id.hr6);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById7;
        this.f428198o = textView3;
        View viewFindViewById8 = context.findViewById(R.id.hr5);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f428199p = (TextView) viewFindViewById8;
        View viewFindViewById9 = context.findViewById(R.id.f41887hr3);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f428200q = (TextView) viewFindViewById9;
        ((lx0.l) n0.c(lx0.l.class)).ya().add(this);
        oj.o0(((TextView) viewFindViewById2).getPaint(), 0.8f);
        oj.o0(textView2.getPaint(), 0.8f);
        ((TextView) viewFindViewById5).setOnClickListener(new n(this));
        textView.setVisibility(8);
        imageView.setVisibility(8);
        textView3.setVisibility(8);
        textView2.setEnabled(false);
    }

    public static final void h(q qVar) {
        qVar.g(0, "");
    }

    @Override // xx0.c, xx0.s
    public void a() {
        super.a();
    }

    @Override // xx0.s
    public void b() {
        u0 u0Var = t0.f344539d;
        o oVar = new o(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(oVar, 400L, false);
    }

    @Override // xx0.c, xx0.s
    public void c(int i16, int i17, i0 confirmData) {
        String str;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator startDelay;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest;
        kotlin.jvm.internal.o.g(confirmData, "confirmData");
        super.c(i16, i17, confirmData);
        u uVar = confirmData.f307452d;
        this.f428201r = uVar;
        p pVar = new p(this, i16);
        TextView textView = this.f428196m;
        textView.setOnClickListener(pVar);
        this.f428195i.setVisibility(0);
        ImageView imageView = this.f428197n;
        imageView.setVisibility(0);
        TextView textView2 = this.f428198o;
        textView2.setVisibility(0);
        textView.setEnabled(true);
        if (uVar == null || (str = ((g0) uVar).field_nickname) == null) {
            str = "";
        }
        textView2.setText(str);
        kotlin.jvm.internal.o.d(uVar);
        g0 g0Var = (g0) uVar;
        i(g0Var.field_openImAppId, ((i2) ((b0) n0.c(b0.class))).Na(g0Var.field_openImAppId, g0Var.field_openImDescWordingId));
        String str2 = confirmData.f307454f;
        boolean z16 = str2 == null || str2.length() == 0;
        TextView textView3 = this.f428200q;
        if (z16) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(confirmData.f307454f);
            textView3.setVisibility(0);
        }
        com.tencent.mm.pluginsdk.ui.u.a(imageView, g0Var.field_username);
        ViewGroup viewGroup = this.f428194h;
        viewGroup.setVisibility(0);
        ox0.m mVar = this.f428175e;
        int i18 = -1;
        if (mVar != null && (openIMKefuStartConversationRequest = ((c1) mVar).f322838c) != null) {
            i18 = openIMKefuStartConversationRequest.f68087f;
        }
        if (!(i18 == 3 || i18 == 5)) {
            viewGroup.setAlpha(1.0f);
            return;
        }
        viewGroup.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup.animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(200L)) == null || (startDelay = duration.setStartDelay(100L)) == null) {
            return;
        }
        startDelay.start();
    }

    @Override // xx0.c, xx0.s
    public void d() {
        ox0.m mVar = this.f428175e;
        boolean z16 = false;
        if (mVar != null && ((c1) mVar).i()) {
            z16 = true;
        }
        if (z16) {
            super.d();
        }
    }

    @Override // xx0.c, xx0.s
    public void e() {
        ox0.m mVar = this.f428175e;
        boolean z16 = false;
        if (mVar != null && ((c1) mVar).h()) {
            z16 = true;
        }
        if (z16) {
            super.e();
        }
    }

    @Override // xx0.c, xx0.s
    public void f(ox0.m confirmController) {
        kotlin.jvm.internal.o.g(confirmController, "confirmController");
        super.f(confirmController);
        this.f428194h.setVisibility(0);
        Activity activity = this.f428174d;
        if (activity instanceof MMActivity) {
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            y9 controller = ((MMActivity) activity).getController();
            Activity activity2 = this.f428174d;
            kotlin.jvm.internal.o.d(activity2);
            controller.H0(activity2.getResources().getColor(R.color.aaw));
        }
    }

    public final void i(String str, String str2) {
        boolean z16 = str2 == null || str2.length() == 0;
        TextView textView = this.f428199p;
        if (z16) {
            textView.setText("");
            textView.setVisibility(8);
            return;
        }
        if (kotlin.jvm.internal.o.b("3552365301", str)) {
            str2 = "@" + str2;
        }
        textView.setText(str2);
        textView.setVisibility(0);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if ((str == null || str.length() == 0) || u0Var == null) {
            return;
        }
        Object obj = u0Var.f264845d;
        if (obj instanceof wx0.k) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.openim.storage.OpenIMWordingInfo");
            wx0.k kVar = (wx0.k) obj;
            String str2 = kVar.field_appid;
            u uVar = this.f428201r;
            if (kotlin.jvm.internal.o.b(str2, uVar != null ? ((g0) uVar).field_openImAppId : null)) {
                String str3 = kVar.field_wordingId;
                u uVar2 = this.f428201r;
                if (kotlin.jvm.internal.o.b(str3, uVar2 != null ? ((g0) uVar2).field_openImDescWordingId : null)) {
                    m2.j("MicroMsg.OpenIMKefuConfirmFullUIModelImpl", "onNotifyChange openImAppId: %s, wordingId: %s, wording: %s", kVar.field_appid, kVar.field_wordingId, kVar.field_wording);
                    i(kVar.field_appid, kVar.field_wording);
                }
            }
        }
    }

    @Override // xx0.c, xx0.s
    public void release() {
        this.f428174d = null;
        ((lx0.l) n0.c(lx0.l.class)).ya().remove(this);
    }
}
