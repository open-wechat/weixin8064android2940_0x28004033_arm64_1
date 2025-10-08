package hf2;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.i8;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import nt0.w1;
import pb0.s3;
import pp2.b8;
import pp2.k9;
import rg0.j1;
import tw4.u7;

/* loaded from: classes9.dex */
public final class y0 extends UIComponent {

    /* renamed from: d */
    public boolean f261244d;

    /* renamed from: e */
    public boolean f261245e;

    /* renamed from: f */
    public String f261246f;

    /* renamed from: g */
    public boolean f261247g;

    /* renamed from: h */
    public long f261248h;

    /* renamed from: i */
    public final int f261249i;

    /* renamed from: m */
    public v1 f261250m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f261244d = true;
        this.f261249i = 2000;
    }

    public static final void B3(y0 y0Var, Context context) {
        y0Var.getClass();
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null || mMActivity.getLifecycle().b() == androidx.lifecycle.n.DESTROYED || mMActivity.getLifecycle().b() == androidx.lifecycle.n.RESUMED || mMActivity.isFinishing() || ((l3) ((b8) bv4.n0.c(b8.class))).Ca(mMActivity) || !((l3) bv4.n0.c(l3.class)).ga(mMActivity)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Kd(mMActivity, null);
    }

    public final void C3(Context context, String str, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ah0.v.S(new if2.c(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3(), str, 0, 4, null).j(), new d0(this, str, context, z16, z17)).m((MMFinderUI) context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x001b  */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D3(android.content.Context r24, java.lang.String r25, int r26, java.lang.Integer r27, boolean r28, int r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hf2.y0.D3(android.content.Context, java.lang.String, int, java.lang.Integer, boolean, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E3(Integer num, Integer num2, Integer num3, String authorFinderUsername, View view, int i16, int i17, di5.l lVar) {
        boolean z16;
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16 || num == null) {
            return;
        }
        synchronized (ff2.f.f228669a) {
            ((HashMap) ff2.f.f228670b).remove(authorFinderUsername);
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.U9).getValue()).p()).intValue() != 1 && (num3 == null || num3.intValue() != 1)) {
            if (i17 == 1) {
                u7.m(getContext(), getContext().getResources().getString(R.string.m42));
                return;
            }
            if (view != null) {
                view.setClickable(false);
            }
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new j0(this, authorFinderUsername, num, num2, i16, view, lVar, null), 3, null);
            return;
        }
        v1 v1Var = new v1(getContext());
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.b2p, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.bys);
        View viewFindViewById2 = viewInflate.findViewById(R.id.hci);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.btf);
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_MEMBER_PAY_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        checkBox.setChecked(((Boolean) objM).booleanValue());
        View viewFindViewById3 = viewInflate.findViewById(R.id.kqx);
        TextView textView = (TextView) viewInflate.findViewById(R.id.kr0);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.kqy);
        View viewFindViewById4 = viewInflate.findViewById(R.id.kr1);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.kr4);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.kr2);
        textView2.setText((num2 == null || num2.intValue() <= 0) ? num.toString() : num2.toString());
        textView4.setText(num.toString());
        qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
        AppCompatActivity activity = getActivity();
        ((s3) g0Var).getClass();
        textView2.setTypeface(r1.H(activity, 3));
        qb0.g0 g0Var2 = (qb0.g0) bv4.n0.c(qb0.g0.class);
        AppCompatActivity activity2 = getActivity();
        ((s3) g0Var2).getClass();
        textView4.setTypeface(r1.H(activity2, 3));
        View viewFindViewById5 = viewInflate.findViewById(R.id.o2);
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.nw);
        Button button = (Button) viewInflate.findViewById(R.id.jfe);
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.kqz);
        kotlin.jvm.internal.o.d(textView5);
        F3(textView5, checkBox, true);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        kotlin.jvm.internal.o.d(textView);
        G3(true, viewFindViewById3, textView, textView2);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        kotlin.jvm.internal.o.d(textView3);
        G3(false, viewFindViewById4, textView3, textView4);
        viewFindViewById3.setOnClickListener(new k0(this, textView6, button, viewFindViewById3, textView, textView2, viewFindViewById4, textView3, textView4, textView5, checkBox));
        viewFindViewById4.setOnClickListener(new l0(this, textView6, button, viewFindViewById3, textView, textView2, viewFindViewById4, textView3, textView4, textView5, checkBox));
        if (this.f261247g) {
            return;
        }
        button.setOnClickListener(new n0(i17, this, checkBox, viewFindViewById5, button, viewFindViewById4, viewFindViewById3, v1Var, authorFinderUsername, num, num2, i16, lVar));
        viewFindViewById.setOnClickListener(new o0(v1Var));
        viewFindViewById2.setOnClickListener(new q0(this, v1Var));
        v1Var.k(viewInflate);
        this.f261244d = true;
        v1Var.q();
    }

    public final void F3(TextView textView, CheckBox checkBox, boolean z16) {
        textView.setOnClickListener(new r0(checkBox));
        i8 i8Var = i8.f96776a;
        if (!z16) {
            String string = getContext().getString(R.string.emm, getContext().getString(R.string.ema), getContext().getString(R.string.end));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            ArrayList arrayList = new ArrayList();
            arrayList.add("https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/XUitUE77PrSs1E17");
            String str = String.format("https://weixin.qq.com/cgi-bin/readtemplate?lang=%s&t=wxbean", Arrays.copyOf(new Object[]{k2.f(getContext())}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            arrayList.add(str);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(getContext().getString(R.string.ema));
            arrayList2.add(getContext().getString(R.string.end));
            i8.f(i8Var, getContext(), textView, "Finder.FinderMemberPayUIC", string, arrayList, arrayList2, null, 64, null);
            return;
        }
        String string2 = getContext().getString(R.string.emn, getContext().getString(R.string.ema), getContext().getString(R.string.en8), getContext().getString(R.string.end));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/XUitUE77PrSs1E17");
        arrayList3.add("https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/3iJr1veYBdD6XWTI");
        String str2 = String.format("https://weixin.qq.com/cgi-bin/readtemplate?lang=%s&t=wxbean", Arrays.copyOf(new Object[]{k2.f(getContext())}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        arrayList3.add(str2);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(getContext().getString(R.string.ema));
        arrayList4.add(getContext().getString(R.string.en8));
        arrayList4.add(getContext().getString(R.string.end));
        i8.f(i8Var, getContext(), textView, "Finder.FinderMemberPayUIC", string2, arrayList3, arrayList4, null, 64, null);
    }

    public final void G3(boolean z16, View layout, TextView tvType, TextView tvPrice) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(tvType, "tvType");
        kotlin.jvm.internal.o.g(tvPrice, "tvPrice");
        if (!z16) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(getResources().getDimensionPixelSize(R.dimen.dv));
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(R.dimen.bh), a3.a(R.color.qb));
            layout.setBackground(gradientDrawable);
            tvType.setTextColor(a3.a(R.color.t_));
            tvPrice.setTextColor(a3.a(R.color.t_));
            return;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(getResources().getDimensionPixelSize(R.dimen.dv));
        gradientDrawable2.setStroke(getResources().getDimensionPixelSize(R.dimen.bh), a3.a(R.color.m));
        gradientDrawable2.setColor(a3.a(R.color.qa));
        layout.setBackground(gradientDrawable2);
        tvType.setTextColor(a3.a(R.color.FG_0));
        tvPrice.setTextColor(a3.a(R.color.FG_0));
    }

    public final v1 I3(Context context, String authorFinderUsername, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(authorFinderUsername, "authorFinderUsername");
        v1 v1Var = new v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.b2q, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        Button button = (Button) viewInflate.findViewById(R.id.c9x);
        oj.o0(button.getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.bys);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.a9m);
        TextView textView = (TextView) viewInflate.findViewById(R.id.o_w);
        View viewFindViewById2 = viewInflate.findViewById(R.id.obc);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById2;
        oj.o0(textView2.getPaint(), 0.8f);
        s1 s1VarB = b32.h.f11556a.b(authorFinderUsername);
        boolean z16 = true;
        Object[] objArr = new Object[1];
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strG0 = s1VarB != null ? s1VarB.G0() : null;
        float textSize = textView2.getTextSize();
        ((w90.e) xVar).getClass();
        objArr[0] = com.tencent.mm.pluginsdk.ui.span.a0.j(context, strG0, textSize);
        textView2.setText(context.getString(R.string.emc, objArr));
        if (i16 != 1 && i16 != 2) {
            textView.setVisibility(0);
            button.setText(R.string.vi);
        }
        ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
        int iC = nk.c(context);
        Point pointB = nk.b(a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z16 = false;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i17 = i19 - iC;
        } else {
            if (i19 >= i18) {
                i18 = i19;
            }
            i17 = i18 - iC;
        }
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        layoutParams.height = (int) (i17 * 0.7d);
        viewInflate.setLayoutParams(layoutParams);
        x05.a.a(imageView, w1.s());
        viewFindViewById.setOnClickListener(new s0(v1Var));
        button.setOnClickListener(new u0(context, i16, authorFinderUsername, v1Var));
        v1Var.k(viewInflate);
        v1Var.q();
        return v1Var;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        String str;
        m2.j("Finder.FinderMemberPayUIC", "onResume:has startSubscribe " + this.f261245e, null);
        if (!this.f261245e || (str = this.f261246f) == null) {
            return;
        }
        C3(getContext(), str, true, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f261244d = true;
        this.f261249i = 2000;
    }
}
