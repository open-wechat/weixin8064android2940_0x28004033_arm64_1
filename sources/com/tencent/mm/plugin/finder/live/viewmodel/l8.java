package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class l8 extends UIComponent implements pp2.r7 {

    /* renamed from: d, reason: collision with root package name */
    public View f110773d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f110774e;

    /* renamed from: f, reason: collision with root package name */
    public MMSwitchBtn f110775f;

    /* renamed from: g, reason: collision with root package name */
    public long f110776g;

    /* renamed from: h, reason: collision with root package name */
    public long f110777h;

    /* renamed from: i, reason: collision with root package name */
    public int f110778i;

    /* renamed from: m, reason: collision with root package name */
    public int f110779m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f110780n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f110781o;

    /* renamed from: p, reason: collision with root package name */
    public n3 f110782p;

    /* renamed from: q, reason: collision with root package name */
    public final di5.l f110783q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110779m = 1;
        this.f110783q = new k8(this, activity);
    }

    public final void B3() {
        if (this.f110779m != 1) {
            View view = this.f110773d;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorHonorRankSwitchUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorHonorRankSwitchUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = this.f110781o;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        View view2 = this.f110773d;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorHonorRankSwitchUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorHonorRankSwitchUIC", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView2 = this.f110781o;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.f110781o;
        if (textView3 != null) {
            String string = getContext().getString(R.string.eis);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getContext().getString(R.string.nnx, string);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            SpannableString spannableString = new SpannableString(string2);
            int I = wk5.n0.I(string2, string, 0, false, 6, null);
            if (I >= 0 && string.length() + I <= string2.length()) {
                spannableString.setSpan(new f8(this), I, string.length() + I, 33);
            }
            textView3.setText(spannableString);
            textView3.setHighlightColor(textView3.getContext().getResources().getColor(android.R.color.transparent));
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
        }
        MMSwitchBtn mMSwitchBtn = this.f110775f;
        if (mMSwitchBtn != null) {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_VISITOR_HONOR_RANK_SWITCH_ENABLE_BOOLEAN_SYNC, Boolean.FALSE);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
            mMSwitchBtn.setCheck(((Boolean) objM).booleanValue());
            mMSwitchBtn.setSwitchListener(new g8(this));
        }
    }

    public final void C3() {
        this.f110776g = getActivity().getIntent().getLongExtra("LIVE_ID", 0L);
        this.f110777h = getActivity().getIntent().getLongExtra("OBJECT_ID", 0L);
        this.f110778i = getIntent().getIntExtra("KEY_SOURCE", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_IS_FROM_SETTING", true);
        this.f110780n = booleanExtra;
        this.f110779m = (booleanExtra || this.f110778i == 2) ? k12.b.f285577e.u1().getInteger(4) : getIntent().getIntExtra("KEY_VISITOR_ROLE", 1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f110773d = findViewById(R.id.f41715h11);
        this.f110781o = (TextView) findViewById(R.id.f41714h10);
        this.f110774e = (ProgressBar) findViewById(R.id.imc);
        this.f110775f = (MMSwitchBtn) findViewById(R.id.nto);
        C3();
        B3();
        MMSwitchBtn mMSwitchBtn = this.f110775f;
        if (mMSwitchBtn != null) {
            s65.a1.h(mMSwitchBtn, new h8());
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f110780n) {
            C3();
            B3();
        }
    }
}
