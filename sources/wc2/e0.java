package wc2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import wq4.kf1;
import wq4.q02;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f390462a;

    /* renamed from: b, reason: collision with root package name */
    public final vc2.a f390463b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f390464c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f390465d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f390466e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f390467f;

    /* renamed from: g, reason: collision with root package name */
    public final MMSwitchBtn f390468g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f390469h;

    /* renamed from: i, reason: collision with root package name */
    public final q02 f390470i;

    /* renamed from: j, reason: collision with root package name */
    public final g f390471j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f390472k;

    public e0(Context context, vc2.a service, View rootView, q02 dataInfo, di5.a hideForNextPanel, di5.a reOpen, di5.l parentOption) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(dataInfo, "dataInfo");
        kotlin.jvm.internal.o.g(hideForNextPanel, "hideForNextPanel");
        kotlin.jvm.internal.o.g(reOpen, "reOpen");
        kotlin.jvm.internal.o.g(parentOption, "parentOption");
        this.f390462a = context;
        this.f390463b = service;
        this.f390464c = hideForNextPanel;
        this.f390465d = reOpen;
        this.f390466e = parentOption;
        this.f390471j = new g(context, service, new z(this), new a0(this));
        View viewFindViewById = rootView.findViewById(R.id.oax);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f390467f = viewGroup;
        viewGroup.setOnClickListener(new w(this));
        View viewFindViewById2 = rootView.findViewById(R.id.m1l);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById2;
        this.f390468g = mMSwitchBtn;
        View viewFindViewById3 = rootView.findViewById(R.id.oap);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f390469h = textView;
        b(mMSwitchBtn.f197967x);
        mMSwitchBtn.setSwitchListener(new x(this));
        this.f390470i = dataInfo;
        kf1 kf1Var = (kf1) dataInfo.getCustom(2);
        if (kf1Var != null) {
            if (kf1Var.getInteger(0) == 1) {
                mMSwitchBtn.setCheck(true);
                viewGroup.setVisibility(0);
                textView.setText(context.getResources().getString(R.string.ebm, Long.valueOf(kf1Var.getLong(1))));
            } else {
                mMSwitchBtn.setCheck(false);
                viewGroup.setVisibility(8);
            }
        }
        this.f390472k = oh5.h.a(new d0(this));
    }

    public static final void a(e0 e0Var, boolean z16) {
        kf1 kf1Var;
        q02 q02Var = e0Var.f390470i;
        if (q02Var != null && (kf1Var = (kf1) q02Var.getCustom(2)) != null) {
            kf1Var.set(0, Integer.valueOf(z16 ? 1 : 0));
            e0Var.f390467f.setVisibility(z16 ? 0 : 8);
            e0Var.f390469h.setText(e0Var.f390462a.getResources().getString(R.string.ebm, Long.valueOf(kf1Var.getLong(1))));
            ((uc2.r) e0Var.f390463b).t1(kf1Var, true);
        }
        e0Var.b(z16);
    }

    public final void b(boolean z16) {
        Context context = this.f390462a;
        String string = context.getString(R.string.ebk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        MMSwitchBtn mMSwitchBtn = this.f390468g;
        if (z16) {
            if (mMSwitchBtn != null) {
                mMSwitchBtn.setContentDescription(context.getString(R.string.efy, string));
                return;
            } else {
                kotlin.jvm.internal.o.o("switchBtn");
                throw null;
            }
        }
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setContentDescription(context.getString(R.string.efx, string));
        } else {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
    }
}
