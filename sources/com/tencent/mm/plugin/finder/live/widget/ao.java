package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a72;

/* loaded from: classes3.dex */
public final class ao extends z0 {
    public final aj0.c N;
    public final com.tencent.mm.plugin.finder.live.plugin.i P;
    public final String Q;
    public CheckBox R;
    public View S;
    public boolean T;
    public final oh5.g U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(Context context, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.N = statusMonitor;
        this.P = basePlugin;
        this.Q = "VoiceRoomLbsRequestPanel";
        this.U = oh5.h.a(new zn(this, context));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.rti);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.R = (CheckBox) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.s2c);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.S = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.o3b);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById3);
        View view = this.S;
        if (view != null) {
            view.setOnClickListener(new wn(this));
        } else {
            kotlin.jvm.internal.o.o("requestBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0, com.tencent.mm.plugin.finder.live.widget.d0
    public void F() throws JSONException {
        super.F();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", W() ? 1 : 0);
        jSONObject.put("type", this.T ? 2 : 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434378r2, strR, 0L, null, null, null, null, null, 252, null);
        this.T = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public String U() {
        return this.Q;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public void X(boolean z16) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j(U(), "mmPermissionCallback hadPermission: " + z16, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16 ? 1 : 2);
        jSONObject.put("element", 3);
        this.T = true;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434375q2, strR, 0L, null, null, null, null, null, 252, null);
        if (z16) {
            T(true);
            return;
        }
        d0.J(this, null, false, 0, 7, null);
        CheckBox checkBox = this.R;
        if (checkBox != null) {
            checkBox.setChecked(false);
        } else {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public void Y(a72 location) {
        kotlin.jvm.internal.o.g(location, "location");
        ((xn) ((oh5.n) this.U).getValue()).b();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.z0
    public void Z(boolean z16) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j(U(), "systemPermissionCallback hadPermission: " + z16, null);
        this.T = true;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z16 ? 1 : 2);
        jSONObject.put("element", 2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434375q2, strR, 0L, null, null, null, null, null, 252, null);
        if (z16) {
            T(true);
            return;
        }
        CheckBox checkBox = this.R;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        checkBox.setChecked(false);
        d0.J(this, null, false, 0, 7, null);
    }

    public final void a0(int i16, int i17, di5.l lVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("element", i17);
        if (lVar != null) {
            lVar.invoke(jSONObject);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434372p2, strR, 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.f45014ds0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }
}
