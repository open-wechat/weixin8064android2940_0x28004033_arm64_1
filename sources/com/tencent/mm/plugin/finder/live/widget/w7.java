package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;

/* loaded from: classes.dex */
public final class w7 extends z0 implements View.OnClickListener {
    public final i72.v3 N;
    public v72.g P;
    public boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(Context context, i72.v3 controller) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.N = controller;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.f39756uh;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.f39756uh);
        if (frameLayout != null) {
            i16 = R.id.che;
            RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) q5.b.a(rootView, R.id.che);
            if (roundCornerRelativeLayout != null) {
                i16 = R.id.rix;
                WeButton weButton = (WeButton) q5.b.a(rootView, R.id.rix);
                if (weButton != null) {
                    i16 = R.id.qrl;
                    RoundCornerLinearLayout roundCornerLinearLayout = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.qrl);
                    if (roundCornerLinearLayout != null) {
                        i16 = R.id.in7;
                        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.in7);
                        if (weImageView != null) {
                            i16 = R.id.rvy;
                            TextView textView = (TextView) q5.b.a(rootView, R.id.rvy);
                            if (textView != null) {
                                i16 = R.id.mvb;
                                WeButton weButton2 = (WeButton) q5.b.a(rootView, R.id.mvb);
                                if (weButton2 != null) {
                                    i16 = R.id.o3b;
                                    TextView textView2 = (TextView) q5.b.a(rootView, R.id.o3b);
                                    if (textView2 != null) {
                                        this.P = new v72.g((RelativeLayout) rootView, frameLayout, roundCornerRelativeLayout, weButton, roundCornerLinearLayout, weImageView, textView, weButton2, textView2);
                                        weButton2.setOnClickListener(this);
                                        v72.g gVar = this.P;
                                        if (gVar == null) {
                                            kotlin.jvm.internal.o.o("uiBinding");
                                            throw null;
                                        }
                                        gVar.f379717b.setOnClickListener(this);
                                        v72.g gVar2 = this.P;
                                        if (gVar2 == null) {
                                            kotlin.jvm.internal.o.o("uiBinding");
                                            throw null;
                                        }
                                        TextView text = gVar2.f379719d;
                                        kotlin.jvm.internal.o.f(text, "text");
                                        com.tencent.mm.ui.sj.a(text);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0, com.tencent.mm.plugin.finder.live.widget.d0
    public void F() throws JSONException {
        super.F();
        if (this.Q) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.W1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", W() ? 1 : 0);
            jSONObject.put("type", 2);
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0, com.tencent.mm.plugin.finder.live.widget.d0
    public void I(d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        this.Q = true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public void X(boolean z16) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j(U(), "mmPermissionCallback hadPermission: " + z16, null);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.V1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16 ? 1 : 2);
        jSONObject.put("element", 3);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        if (z16) {
            T(true);
        } else {
            d0.J(this, null, false, 0, 7, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public void Y(a72 location) {
        kotlin.jvm.internal.o.g(location, "location");
        d0.h(this, false, 1, null);
        String str = this.H;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onGetLocationDone start set cmd", null);
        i72.v3 v3Var = this.N;
        if (v3Var != null) {
            String string = location.getString(2);
            if (string == null) {
                string = "";
            }
            v3Var.P3(string, str);
        }
        if (v3Var != null) {
            v3Var.O3(134217728, true, new v7(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public void Z(boolean z16) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j(U(), "systemPermissionCallback hadPermission: " + z16, null);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.V1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16 ? 1 : 2);
        jSONObject.put("element", 2);
        pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
        if (z16) {
            T(true);
        } else {
            d0.J(this, null, false, 0, 7, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dqv;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorVoiceLBSGuidePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.g gVar = this.P;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = gVar.f379718c.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.V1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("element", 1);
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            if (!com.tencent.mm.sdk.platformtools.l2.a()) {
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                Context context = this.f111497e;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = context.getString(R.string.mlf);
                b4Var.c();
                com.tencent.mm.sdk.platformtools.m2.j(this.H, "isGpsEnable false", null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorVoiceLBSGuidePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (!W()) {
                this.K = false;
                d0.h(this, false, 1, null);
            }
            T(true);
        } else {
            v72.g gVar2 = this.P;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = gVar2.f379717b.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                i72.v3 v3Var = this.N;
                if (v3Var != null) {
                    v3Var.P3("", "DisableShow");
                }
                d0.h(this, false, 1, null);
                bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa qaVar2 = (pp2.qa) mVarC2;
                yc2.i4 i4Var2 = yc2.i4.V1;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", 2);
                jSONObject2.put("element", 1);
                pp2.qa.L6(qaVar2, i4Var2, jSONObject2.toString(), null, 4, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorVoiceLBSGuidePanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View r(md2.n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return LayoutInflater.from(this.f111497e).inflate(R.layout.dqv, (ViewGroup) m(), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }
}
