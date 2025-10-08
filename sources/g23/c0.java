package g23;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class c0 extends UIComponent implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public Point f235165d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f235166e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f235167f;

    /* renamed from: g, reason: collision with root package name */
    public MMEditText f235168g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f235169h;

    /* renamed from: i, reason: collision with root package name */
    public long f235170i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.luckymoney.model.j f235171m;

    /* renamed from: n, reason: collision with root package name */
    public e4 f235172n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f235173o;

    /* renamed from: p, reason: collision with root package name */
    public z3 f235174p;

    /* renamed from: q, reason: collision with root package name */
    public int f235175q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f235176r;

    /* renamed from: s, reason: collision with root package name */
    public final Map f235177s;

    /* renamed from: t, reason: collision with root package name */
    public String f235178t;

    /* renamed from: u, reason: collision with root package name */
    public String f235179u;

    /* renamed from: v, reason: collision with root package name */
    public String f235180v;

    /* renamed from: w, reason: collision with root package name */
    public String f235181w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f235165d = new Point();
        this.f235166e = new ArrayList();
        this.f235177s = new LinkedHashMap();
        this.f235178t = "";
        this.f235179u = "";
        this.f235180v = "";
        this.f235181w = "";
    }

    public final boolean B3() {
        RelativeLayout relativeLayoutI3 = I3();
        if ((relativeLayoutI3 != null && relativeLayoutI3.getVisibility() == 0) && this.f235173o) {
            RelativeLayout relativeLayoutI32 = I3();
            if (relativeLayoutI32 != null && relativeLayoutI32.getVisibility() == 0) {
                LinearLayout linearLayoutJ3 = J3();
                if (linearLayoutJ3 != null && linearLayoutJ3.getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void C3() {
        MMScrollView mMScrollView;
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        if (luckyMoneyNewPrepareUI != null && (mMScrollView = luckyMoneyNewPrepareUI.f137601y) != null) {
            mMScrollView.postDelayed(new b(this), 150L);
        }
        AppCompatActivity activity2 = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
        if (luckyMoneyNewPrepareUI2 != null) {
            luckyMoneyNewPrepareUI2.hideVKB();
        }
    }

    public final void D3(boolean z16) {
        AppCompatActivity activity = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        boolean z17 = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.f137560c2 : false;
        AppCompatActivity activity2 = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
        boolean zZ6 = luckyMoneyNewPrepareUI2 != null ? luckyMoneyNewPrepareUI2.Z6() : false;
        boolean zB3 = B3();
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[doHideRootLl] isNewStyle\uff1a" + z17 + "\u3001usingSkin\uff1a" + zZ6 + "\u3001isInRecommendStyle\uff1a" + zB3, null);
        if (!zB3) {
            m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[doHideRootLl] has gone,return", null);
            return;
        }
        this.f235173o = false;
        LinearLayout linearLayoutJ3 = J3();
        if (linearLayoutJ3 != null) {
            linearLayoutJ3.setVisibility(8);
        }
        AppCompatActivity activity3 = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI3 = activity3 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity3 : null;
        RelativeLayout relativeLayout = luckyMoneyNewPrepareUI3 != null ? luckyMoneyNewPrepareUI3.A : null;
        float fB = is4.a.b(getContext(), 8);
        boolean z18 = (12 & 4) != 0;
        boolean z19 = (12 & 8) != 0;
        if (relativeLayout != null) {
            relativeLayout.setOutlineProvider(new t55.a(z18, z19, fB));
        }
        if (relativeLayout != null) {
            relativeLayout.setClipToOutline(true);
        }
        F3(I3(), 0.0f);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[11];
        objArr[0] = 19;
        objArr[1] = 0;
        objArr[2] = this.f235179u;
        AppCompatActivity activity4 = getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI4 = activity4 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity4 : null;
        objArr[3] = luckyMoneyNewPrepareUI4 != null ? luckyMoneyNewPrepareUI4.g7() : null;
        objArr[4] = "";
        objArr[5] = "";
        objArr[6] = K3();
        objArr[7] = Integer.valueOf(this.f235166e.size());
        objArr[8] = this.f235180v;
        objArr[9] = 0;
        objArr[10] = "";
        g0Var.c(18890, objArr);
    }

    public final void E3(View view, float f16, float f17, long j16) {
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/recommend/LuckyMoneyNewPrepareUIRecommendUIC", "doViewAnimatorAlpha", "(Landroid/view/View;FFJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/recommend/LuckyMoneyNewPrepareUIRecommendUIC", "doViewAnimatorAlpha", "(Landroid/view/View;FFJ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.addUpdateListener(new k(view));
        valueAnimatorOfFloat.start();
    }

    public final void F3(RelativeLayout relativeLayout, float f16) {
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            float f17 = 0.0f;
            if (f16 > 0.0f) {
                c0Var.f292771d = true;
            } else {
                float f18 = layoutParams.height;
                c0Var.f292771d = false;
                f17 = f18;
                f16 = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f17, f16);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new l(layoutParams, relativeLayout, c0Var, this));
            valueAnimatorOfFloat.addListener(new m(c0Var, relativeLayout));
            valueAnimatorOfFloat.start();
        }
    }

    public final WxRecyclerView G3() {
        return (WxRecyclerView) findViewById(R.id.tfj);
    }

    public final RelativeLayout I3() {
        return (RelativeLayout) findViewById(R.id.tfg);
    }

    public final LinearLayout J3() {
        return (LinearLayout) findViewById(R.id.tfl);
    }

    public final String K3() {
        Editable text;
        String string;
        MMEditText mMEditText = this.f235168g;
        return (mMEditText == null || (text = mMEditText.getText()) == null || (string = text.toString()) == null) ? "" : string;
    }

    public final void L3(boolean z16) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f235167f;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("mSkinAdapter");
            throw null;
        }
        wxRecyclerAdapter.notifyDataSetChanged();
        StringBuilder sb6 = new StringBuilder("[updateRecommendList] itemCount: ");
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f235167f;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("mSkinAdapter");
            throw null;
        }
        sb6.append(wxRecyclerAdapter2.getItemCount());
        sb6.append("\uff0cneedUpdateAnimator\uff1a");
        sb6.append(z16);
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", sb6.toString(), null);
        if (z16) {
            E3(G3(), 0.0f, 1.0f, 300L);
            WxRecyclerView wxRecyclerViewG3 = G3();
            if (wxRecyclerViewG3 != null) {
                wxRecyclerViewG3.post(new b0(this));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    @Override // com.tencent.mm.ui.tools.w3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n2(int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g23.c0.n2(int, boolean):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[onDestroy]", null);
        e4 e4Var = this.f235172n;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f235174p;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        z3 z3Var = this.f235174p;
        if (z3Var != null) {
            z3Var.e();
        }
    }
}
