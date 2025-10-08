package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class wg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f128192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f128193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f128194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yg f128195g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f128196h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f128197i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f128198m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128199n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f128200o;

    public wg(boolean[] zArr, di5.a aVar, TextView textView, yg ygVar, boolean z16, View view, View view2, c75.s0 s0Var, long j16) {
        this.f128192d = zArr;
        this.f128193e = aVar;
        this.f128194f = textView;
        this.f128195g = ygVar;
        this.f128196h = z16;
        this.f128197i = view;
        this.f128198m = view2;
        this.f128199n = s0Var;
        this.f128200o = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        g42.d dVarR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$showFollowAnim$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f128192d;
        if (zArr[0]) {
            zArr[0] = false;
        } else {
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.m7("ce_feed_follow", "<FeedFollow>");
            rVar.r2("ce_feed_follow", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_feed_follow");
        }
        this.f128193e.invoke();
        TextView followTv = this.f128194f;
        followTv.setText(R.string.f48108fw4);
        yg ygVar = this.f128195g;
        Resources resources = ygVar.getContext().getResources();
        boolean z16 = this.f128196h;
        followTv.setTextColor(resources.getColor(z16 ? R.color.BW_0_Alpha_0_3 : R.color.f36081u4));
        kotlin.jvm.internal.o.f(followTv, "$followTv");
        com.tencent.mm.ui.sj.c(followTv);
        View view2 = this.f128197i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$showFollowAnim$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$showFollowAnim$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c75.s0 s0Var = this.f128199n;
        Drawable drawable = s0Var.f20431e.getDrawable(z16 ? R.drawable.f38445yx : R.drawable.f38444yw);
        View view3 = this.f128198m;
        view3.setBackground(drawable);
        int dimensionPixelOffset = s0Var.f20431e.getResources().getDimensionPixelOffset(R.dimen.f36462bl);
        view3.setPadding(dimensionPixelOffset, view3.getPaddingTop(), dimensionPixelOffset, view3.getPaddingBottom());
        view3.setOnClickListener(null);
        kotlin.jvm.internal.o.d(view);
        j42.a1.d(view);
        Activity context = ygVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(25, this.f128200o));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFollowAnimUIC$showFollowAnim$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
