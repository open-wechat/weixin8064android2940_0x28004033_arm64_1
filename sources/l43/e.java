package l43;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.x9;
import java.util.Arrays;
import s65.a1;

/* loaded from: classes3.dex */
public abstract class e implements n, h53.c, x9 {

    /* renamed from: d */
    public final p f295700d;

    /* renamed from: e */
    public final String f295701e;

    /* renamed from: f */
    public String f295702f;

    /* renamed from: g */
    public View f295703g;

    /* renamed from: h */
    public Context f295704h;

    /* renamed from: i */
    public int f295705i;

    /* renamed from: m */
    public r f295706m;

    /* renamed from: n */
    public boolean f295707n;

    public e(p apiCenter, String logLabel) {
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        kotlin.jvm.internal.o.g(logLabel, "logLabel");
        this.f295700d = apiCenter;
        this.f295701e = logLabel;
        this.f295702f = "";
        this.f295705i = -1;
    }

    private final String H(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" {holder@" + this.f295702f + " #" + this.f295705i + '}');
        return sb6.toString();
    }

    @Override // l43.l
    public void B() {
        this.f295707n = true;
    }

    @Override // l43.n
    public p C() {
        return this.f295700d;
    }

    public abstract View E(Context context);

    public final Context F() {
        Context context = this.f295704h;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.o.o("context");
        throw null;
    }

    public final View G() {
        View view = this.f295703g;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("rootView");
        throw null;
    }

    public final void I(String format, Object... args) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(args, "args");
        H(format);
        Arrays.copyOf(args, args.length);
    }

    public final void J(String format, Object... args) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(args, "args");
        m2.e(this.f295701e, H(format), Arrays.copyOf(args, args.length));
    }

    public final void K(String format, Object... args) {
        kotlin.jvm.internal.o.g(format, "format");
        kotlin.jvm.internal.o.g(args, "args");
        m2.j(this.f295701e, H(format), Arrays.copyOf(args, args.length));
    }

    public final void L() {
        h53.m mVar = new h53.m(F(), this, this.f295707n);
        Context context = mVar.f259186a;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        if (mVar.b(activity) || mVar.a()) {
            a1.f(new h53.k(mVar));
        } else {
            a1.f(new h53.l(mVar));
        }
    }

    @Override // l43.l
    public void b(r bindContext) {
        k kVar;
        kotlin.jvm.internal.o.g(bindContext, "bindContext");
        this.f295705i = bindContext.f295712b;
        this.f295706m = bindContext;
        StringBuilder sb6 = new StringBuilder("bindLayer mediaId: ");
        r rVar = this.f295706m;
        sb6.append((rVar == null || (kVar = rVar.f295711a) == null) ? null : kVar.getId());
        K(sb6.toString(), new Object[0]);
        Context contextF = F();
        MMActivity mMActivity = contextF instanceof MMActivity ? (MMActivity) contextF : null;
        if (mMActivity != null) {
            mMActivity.addOnConfigurationChangedListener(this);
        }
    }

    @Override // l43.l
    public void h() {
        this.f295707n = false;
    }

    @Override // l43.n
    public void o(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.f295702f = str;
    }

    @Override // com.tencent.mm.ui.x9
    public void onConfigurationChanged(Configuration newConfig) {
        Activity activity;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        h53.m mVar = new h53.m(F(), this, this.f295707n);
        boolean zA = mVar.a();
        int i16 = newConfig.orientation;
        Context context = mVar.f259186a;
        if (i16 == 1 || zA) {
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return;
            }
            View decorView = activity.getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            decorView.getViewTreeObserver().addOnGlobalLayoutListener(new h53.j(decorView, activity, mVar));
            return;
        }
        if (i16 == 2) {
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return;
            }
            View decorView2 = activity.getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView2, "getDecorView(...)");
            decorView2.getViewTreeObserver().addOnGlobalLayoutListener(new h53.i(decorView2, activity, mVar));
        }
    }

    public void q(int i16, int i17) {
        L();
    }

    @Override // l43.l
    public void recycle() {
        Context contextF = F();
        MMActivity mMActivity = contextF instanceof MMActivity ? (MMActivity) contextF : null;
        if (mMActivity != null) {
            mMActivity.removeOnConfigurationChangedListener(this);
        }
        this.f295707n = false;
    }

    @Override // l43.l
    public void s(View parentView) {
        kotlin.jvm.internal.o.g(parentView, "parentView");
        Context context = parentView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f295704h = context;
        Context context2 = parentView.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        View viewE = E(context2);
        kotlin.jvm.internal.o.g(viewE, "<set-?>");
        this.f295703g = viewE;
        ViewGroup viewGroup = parentView instanceof ViewGroup ? (ViewGroup) parentView : null;
        if (viewGroup != null) {
            viewGroup.addView(G());
        }
    }

    public void u() {
    }

    public void v() {
    }

    public /* synthetic */ e(p pVar, String str, int i16, kotlin.jvm.internal.i iVar) {
        this(pVar, (i16 & 2) != 0 ? "" : str);
    }
}
