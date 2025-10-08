package lb1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class y1 extends f implements a41.d {
    public final ArrayList A;
    public di5.l B;
    public di5.a C;
    public di5.a D;
    public di5.a E;
    public di5.a F;
    public di5.a G;
    public di5.l H;

    /* renamed from: y */
    public final String f297324y;

    /* renamed from: z */
    public l0 f297325z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(Context context, String appId, nb1.g windowAndroid) {
        super(context, windowAndroid);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        this.f297324y = appId;
        this.A = new ArrayList();
        this.B = p1.f297243d;
        this.C = s1.f297263d;
        this.D = r1.f297256d;
        this.E = t1.f297271d;
        this.F = q1.f297250d;
        this.G = u1.f297281d;
        this.H = v1.f297286d;
        this.f297131v = new m1(this);
        this.f297123n.setOnClickListener(new n1(this));
        this.f297127r.setOnClickListener(new o1(this));
        this.f297125p.setVisibility(0);
    }

    @Override // wd1.b2
    public boolean a() {
        return false;
    }

    @Override // a41.d
    public void j(boolean z16) throws Resources.NotFoundException {
        int i16 = z16 ? 0 : 8;
        ImageView imageView = this.f297123n;
        imageView.setVisibility(i16);
        if (!z16) {
            imageView.setOnClickListener(null);
            return;
        }
        Context context = getContext();
        Context context2 = getContext();
        Object obj = u3.j.f369215a;
        Drawable drawableE = gk.e(context, R.raw.icon_info, u3.f.a(context2, R.color.BW_0_Alpha_0_3));
        this.f297132w = drawableE;
        imageView.setVisibility(8);
        if (drawableE != null) {
            imageView.setImageDrawable(this.f297132w);
            imageView.setVisibility(0);
        }
        imageView.setContentDescription(getContext().getString(R.string.r9));
        imageView.setOnClickListener(new x1(this));
    }

    @Override // ib1.k0
    public ib1.j0 k(com.tencent.mm.plugin.appbrand.y component, String str, com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var) {
        nb1.g gVarE0;
        kotlin.jvm.internal.o.g(component, "component");
        AppBrandRuntime runtime = component.getRuntime();
        if (runtime == null || (gVarE0 = runtime.k0()) == null) {
            gVarE0 = component.e0();
            kotlin.jvm.internal.o.d(gVarE0);
        }
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        wd1.z1 z1Var = new wd1.z1(q1Var, str, context, this.f297117e.getMeasuredHeight(), gVarE0);
        z1Var.e(this.f297133x);
        return z1Var;
    }

    @Override // ib1.i0
    public void l(com.tencent.mm.plugin.appbrand.y component) {
        kotlin.jvm.internal.o.g(component, "component");
        b(this.f297133x);
        ((wd1.c0) u(component)).b(this);
    }

    @Override // a41.d
    public void setDialogApplyWording(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        TextView textView = this.f297124o;
        textView.setText(wording);
        textView.setVisibility(wk5.n0.K(wording) ? 8 : 0);
    }

    @Override // a41.d
    public void setDialogRequestDesc(String wording) {
        kotlin.jvm.internal.o.g(wording, "wording");
        this.f297121i.setText(wording);
    }

    @Override // a41.d
    public void setDialogSubDesc(String desc) {
        kotlin.jvm.internal.o.g(desc, "desc");
        TextView textView = this.f297122m;
        textView.setVisibility(0);
        textView.setText(desc);
    }

    @Override // a41.d
    public void setOnAccept(di5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        this.B = lVar;
    }

    @Override // a41.d
    public void setOnAddPhoneNumber(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.F = aVar;
    }

    @Override // a41.d
    public void setOnCancel(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.D = aVar;
    }

    @Override // a41.d
    public void setOnDeny(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.C = aVar;
    }

    @Override // a41.d
    public void setOnExplain(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.E = aVar;
    }

    @Override // a41.d
    public void setOnManagePhoneNumber(di5.a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        this.G = aVar;
    }

    @Override // a41.d
    public void setOnPhoneItemSelect(di5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        this.H = lVar;
    }

    @Override // a41.d
    public void setPhoneItems(ArrayList value) {
        kotlin.jvm.internal.o.g(value, "value");
        ArrayList arrayList = this.A;
        arrayList.clear();
        arrayList.addAll(value);
        zc1.k0.b(new w1(this));
    }

    @Override // a41.d
    public ib1.i0 z(com.tencent.mm.plugin.appbrand.y component, String appId, j2 j2Var, PhoneItem phoneItem, f0 f0Var) {
        nb1.g gVarE0;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        AppBrandRuntime runtime = component.getRuntime();
        if (runtime == null || (gVarE0 = runtime.k0()) == null) {
            gVarE0 = component.e0();
            kotlin.jvm.internal.o.d(gVarE0);
        }
        nb1.g gVar = gVarE0;
        int measuredHeight = this.f297117e.getMeasuredHeight();
        int iC = com.tencent.mm.plugin.appbrand.widget.input.k2.c(getContext()) + lk.a(getContext(), 150);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new z3(context, measuredHeight < iC ? iC : measuredHeight, gVar, appId, j2Var, phoneItem, f0Var);
    }
}
