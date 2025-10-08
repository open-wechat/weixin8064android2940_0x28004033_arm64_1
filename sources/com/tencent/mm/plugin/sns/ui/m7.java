package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class m7 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f159903a;

    /* renamed from: b, reason: collision with root package name */
    public final View.OnClickListener f159904b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f159905c;

    /* renamed from: e, reason: collision with root package name */
    public final Animation f159907e;

    /* renamed from: f, reason: collision with root package name */
    public final Animation f159908f;

    /* renamed from: d, reason: collision with root package name */
    public AbsoluteLayout f159906d = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f159909g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f159910h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f159911i = -1;

    public m7(Context context, com.tencent.mm.plugin.sns.ui.listener.i iVar, FrameLayout frameLayout, View view) {
        this.f159903a = context;
        this.f159904b = iVar.N;
        this.f159905c = frameLayout;
        this.f159907e = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 1.0f, 1, 0.0f);
        this.f159907e = AnimationUtils.loadAnimation(context, R.anim.f34605an);
        this.f159908f = new ScaleAnimation(1.0f, 1.0f, 1.0f, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f159908f = AnimationUtils.loadAnimation(context, R.anim.f34606ao);
    }

    public static /* synthetic */ boolean a(m7 m7Var, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        m7Var.f159909g = z16;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        return z16;
    }

    public boolean b(View view, boolean z16, boolean z17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("addUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        if (this.f159909g) {
            SnsMethodCalculate.markEndTimeMs("addUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
            return false;
        }
        AbsoluteLayout absoluteLayout = this.f159906d;
        if (absoluteLayout != null) {
            if (absoluteLayout.getTag() instanceof l7) {
                View view2 = ((l7) this.f159906d.getTag()).f159717a;
                SnsMethodCalculate.markStartTimeMs("closeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
                this.f159909g = true;
                Animation animation = this.f159908f;
                view2.startAnimation(animation);
                animation.setAnimationListener(new k7(this, view2));
                SnsMethodCalculate.markEndTimeMs("closeAdUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
            } else {
                c();
            }
            SnsMethodCalculate.markEndTimeMs("addUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
            return false;
        }
        if (view.getTag() == null || !(view.getTag() instanceof pw3.m)) {
            SnsMethodCalculate.markEndTimeMs("addUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
            return false;
        }
        pw3.m mVar = (pw3.m) view.getTag();
        String str = mVar.f331534b;
        Context context = this.f159903a;
        AbsoluteLayout absoluteLayout2 = new AbsoluteLayout(context);
        this.f159906d = absoluteLayout2;
        absoluteLayout2.setId(R.id.f39474md);
        this.f159905c.addView(this.f159906d);
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 88.0f);
        int iD2 = com.tencent.mm.sdk.platformtools.j.d(context, 30.0f);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.c8l, (ViewGroup) null);
        viewInflate.setOnClickListener(this.f159904b);
        viewInflate.setTag(mVar);
        int iA = z16 ? com.tencent.mm.ui.nk.a(context) : 0;
        int[] iArr = new int[2];
        int titleLocation = context instanceof MMActivity ? ((MMActivity) context).getTitleLocation() : 0;
        if (titleLocation <= 0) {
            titleLocation = context.getResources().getDimensionPixelSize(R.dimen.f36438ay);
        }
        mVar.f331533a.getLocationInWindow(iArr);
        SnsMethodCalculate.markStartTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        int iQ = com.tencent.mm.ui.oj.q(context);
        SnsMethodCalculate.markEndTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        this.f159911i = iQ;
        if (this.f159910h) {
            titleLocation = is4.a.b(context, 2);
            this.f159911i = 0;
        }
        AbsoluteLayout.LayoutParams layoutParams = new AbsoluteLayout.LayoutParams(-2, -2, iArr[0] - iD, (((iArr[1] - this.f159911i) - titleLocation) + iD2) - iA);
        this.f159906d.setTag(new l7(this, str, viewInflate));
        this.f159906d.addView(viewInflate, layoutParams);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/OpenIMUnlikeHelper", "addUnLikeView", "(Landroid/view/View;ZZ)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/sns/ui/OpenIMUnlikeHelper", "addUnLikeView", "(Landroid/view/View;ZZ)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f159909g = true;
        new com.tencent.mm.sdk.platformtools.q3().post(new i7(this, view, viewInflate));
        SnsMethodCalculate.markEndTimeMs("addUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        return true;
    }

    public boolean c() {
        SnsMethodCalculate.markStartTimeMs("removeUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        AbsoluteLayout absoluteLayout = this.f159906d;
        if (absoluteLayout == null) {
            this.f159909g = false;
            SnsMethodCalculate.markEndTimeMs("removeUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
            return false;
        }
        this.f159905c.removeView(absoluteLayout);
        this.f159906d = null;
        SnsMethodCalculate.markEndTimeMs("removeUnLikeView", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        return true;
    }

    public m7(Context context, View.OnClickListener onClickListener, FrameLayout frameLayout, View view) {
        this.f159903a = context;
        this.f159904b = onClickListener;
        this.f159905c = frameLayout;
        this.f159907e = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 1.0f, 1, 0.0f);
        this.f159907e = AnimationUtils.loadAnimation(context, R.anim.f34605an);
        this.f159908f = new ScaleAnimation(1.0f, 1.0f, 1.0f, 0.0f, 1, 1.0f, 1, 0.0f);
        this.f159908f = AnimationUtils.loadAnimation(context, R.anim.f34606ao);
    }
}
