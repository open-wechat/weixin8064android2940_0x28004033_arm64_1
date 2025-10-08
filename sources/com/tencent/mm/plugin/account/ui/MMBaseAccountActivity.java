package com.tencent.mm.plugin.account.ui;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.tencent.mm.MMMaxWidthLinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.wj;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/account/ui/MMBaseAccountActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/ui/tools/w3;", "<init>", "()V", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public abstract class MMBaseAccountActivity extends MMSecDataActivity implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: e, reason: collision with root package name */
    public ScrollView f69133e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f69134f;

    /* renamed from: g, reason: collision with root package name */
    public ValueAnimator f69135g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f69136h;

    /* renamed from: i, reason: collision with root package name */
    public int f69137i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.tools.z3 f69138m;

    public static final void L6(MMBaseAccountActivity mMBaseAccountActivity) {
        View currentFocus = mMBaseAccountActivity.getWindow().getCurrentFocus();
        if (currentFocus != null) {
            int[] iArr = new int[2];
            currentFocus.getLocationInWindow(iArr);
            int height = iArr[1] + currentFocus.getHeight() + wj.a(currentFocus);
            ViewParent parent = currentFocus.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.getLocationInWindow(iArr);
                height = iArr[1] + viewGroup.getHeight();
            }
            Rect rect = new Rect();
            mMBaseAccountActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int i16 = height - rect.bottom;
            int i17 = -is4.a.b(mMBaseAccountActivity.getContext(), 56);
            if (i16 > i17) {
                ScrollView scrollView = mMBaseAccountActivity.f69133e;
                if (scrollView == null) {
                    kotlin.jvm.internal.o.o("scrollView");
                    throw null;
                }
                int scrollY = (i16 + scrollView.getScrollY()) - i17;
                ScrollView scrollView2 = mMBaseAccountActivity.f69133e;
                if (scrollView2 != null) {
                    scrollView2.post(new d7(scrollY, mMBaseAccountActivity));
                } else {
                    kotlin.jvm.internal.o.o("scrollView");
                    throw null;
                }
            }
        }
    }

    public View M6() {
        return null;
    }

    public int N6() {
        return 0;
    }

    public void O6() {
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(getContainerActivity());
        this.f69138m = z3Var;
        z3Var.f197543b = this;
        View viewFindViewById = findViewById(R.id.mcm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f69133e = (ScrollView) viewFindViewById;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.f42219tg5);
        View viewFindViewById2 = findViewById(R.id.sgx);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f69134f = (LinearLayout) viewFindViewById2;
        int iN6 = N6();
        if (iN6 != 0) {
            LayoutInflater.from(this).inflate(iN6, (ViewGroup) linearLayout, true);
        }
        View viewM6 = M6();
        if (viewM6 != null) {
            LinearLayout linearLayout2 = this.f69134f;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("bottomContainer");
                throw null;
            }
            linearLayout2.addView(viewM6);
        }
        if (oj.A()) {
            MMMaxWidthLinearLayout mMMaxWidthLinearLayout = (MMMaxWidthLinearLayout) findViewById(R.id.hdq);
            double d16 = getResources().getDisplayMetrics().heightPixels;
            mMMaxWidthLinearLayout.setPadding(mMMaxWidthLinearLayout.getPaddingLeft(), (int) (0.1d * d16), mMMaxWidthLinearLayout.getPaddingRight(), (int) (d16 * 0.15d));
            mMMaxWidthLinearLayout.setMaxWidthDp(getContext().getResources().getDimension(R.dimen.ame));
        }
        if (eo.h.c(30)) {
            LinearLayout linearLayout3 = this.f69134f;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.o.o("bottomContainer");
                throw null;
            }
            linearLayout3.setWindowInsetsAnimationCallback(new k7(linearLayout3, new e7(this)));
            kotlin.jvm.internal.o.d(linearLayout);
            linearLayout.setWindowInsetsAnimationCallback(new k7(linearLayout, f7.f69525d));
        }
    }

    public final void P6(View view, int i16, int i17, di5.a aVar) {
        ValueAnimator valueAnimator = this.f69135g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
            valueAnimatorOfInt.setDuration(175L);
            valueAnimatorOfInt.addUpdateListener(new i7(layoutParams, view));
            valueAnimatorOfInt.start();
            valueAnimatorOfInt.addListener(new j7(aVar));
            this.f69135g = valueAnimatorOfInt;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e_f;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        boolean z17 = i16 > 0;
        if (!z17 && this.f69136h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSheetActivity", "keyboard hide", null);
            this.f69136h = false;
            if (eo.h.c(30)) {
                LinearLayout linearLayout = this.f69134f;
                if (linearLayout != null) {
                    linearLayout.setPadding(0, 0, 0, 0);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("bottomContainer");
                    throw null;
                }
            }
            ScrollView scrollView = this.f69133e;
            if (scrollView == null) {
                kotlin.jvm.internal.o.o("scrollView");
                throw null;
            }
            int height = scrollView.getHeight();
            ScrollView scrollView2 = this.f69133e;
            if (scrollView2 != null) {
                P6(scrollView, height, scrollView2.getHeight() + this.f69137i, new g7(this));
                return;
            } else {
                kotlin.jvm.internal.o.o("scrollView");
                throw null;
            }
        }
        if (!z17 || this.f69136h) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSheetActivity", "keyboard show", null);
        this.f69136h = true;
        this.f69137i = i16;
        if (eo.h.c(30)) {
            LinearLayout linearLayout2 = this.f69134f;
            if (linearLayout2 != null) {
                linearLayout2.setPadding(0, 0, 0, this.f69137i);
                return;
            } else {
                kotlin.jvm.internal.o.o("bottomContainer");
                throw null;
            }
        }
        ScrollView scrollView3 = this.f69133e;
        if (scrollView3 == null) {
            kotlin.jvm.internal.o.o("scrollView");
            throw null;
        }
        int height2 = scrollView3.getHeight();
        ScrollView scrollView4 = this.f69133e;
        if (scrollView4 != null) {
            P6(scrollView3, height2, scrollView4.getHeight() - this.f69137i, new h7(this));
        } else {
            kotlin.jvm.internal.o.o("scrollView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().getDecorView().setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.f35332c));
        hideActionbarLine();
        O6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.f69138m;
        if (z3Var != null) {
            z3Var.d();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.ui.tools.z3 z3Var = this.f69138m;
        if (z3Var != null) {
            z3Var.e();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        com.tencent.mm.ui.tools.z3 z3Var = this.f69138m;
        if (z3Var != null) {
            z3Var.e();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }
}
