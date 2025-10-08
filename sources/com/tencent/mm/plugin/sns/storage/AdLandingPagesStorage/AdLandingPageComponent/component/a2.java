package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.VideoFullScreenActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a2 {

    /* renamed from: d */
    public final Context f155306d;

    /* renamed from: e */
    public nx3.d0 f155307e;

    /* renamed from: f */
    public int f155308f;

    /* renamed from: g */
    public int f155309g = 0;

    /* renamed from: h */
    public long f155310h = 0;

    /* renamed from: i */
    public long f155311i = 0;

    /* renamed from: m */
    public boolean f155312m = false;

    /* renamed from: n */
    public View f155313n = null;

    /* renamed from: o */
    public final ViewGroup f155314o;

    /* renamed from: p */
    public final int f155315p;

    /* renamed from: q */
    public final int f155316q;

    /* renamed from: r */
    public final int f155317r;

    public a2(Context context, nx3.d0 d0Var, ViewGroup viewGroup) {
        this.f155317r = 0;
        this.f155306d = context;
        this.f155307e = d0Var;
        this.f155314o = viewGroup;
        int[] iArrC = ka.c(context);
        this.f155315p = iArrC[0];
        int i16 = iArrC[1];
        this.f155316q = i16;
        if (oj.u(context, false)) {
            int iP = oj.p(context);
            this.f155316q = i16 - iP;
            this.f155317r = iP;
        }
    }

    public boolean A(JSONArray jSONArray) {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return false;
    }

    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (p() == 0) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return false;
        }
        if (this.f155307e.f315141x) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return false;
        }
        try {
            jSONObject.put("cid", x());
            jSONObject.put(gl.m.COL_EXPOSURECOUNT, p());
            jSONObject.put("stayTime", u());
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Sns.AdLandingPageBaseComponent", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return false;
        }
    }

    public void C(Map map) {
        SnsMethodCalculate.markStartTimeMs("setOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("setOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void E(nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        nx3.d0 d0VarM = m();
        if (d0VarM == d0Var) {
            SnsMethodCalculate.markEndTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return;
        }
        if (d0VarM != null && d0VarM.equals(d0Var)) {
            SnsMethodCalculate.markEndTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("setmAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        this.f155307e = d0Var;
        SnsMethodCalculate.markEndTimeMs("setmAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        j();
        f();
        SnsMethodCalculate.markEndTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (this.f155312m) {
            SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return;
        }
        this.f155312m = true;
        this.f155310h = System.currentTimeMillis();
        this.f155309g++;
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        K();
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (!this.f155312m) {
            SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return;
        }
        this.f155312m = false;
        if (this.f155310h > 0) {
            this.f155311i += System.currentTimeMillis() - this.f155310h;
        }
        this.f155310h = 0L;
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        View view = this.f155313n;
        if (view == null) {
            IllegalStateException illegalStateException = new IllegalStateException("set field contentView first");
            SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            throw illegalStateException;
        }
        if (this.f155307e != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                nx3.d0 d0Var = this.f155307e;
                float f16 = d0Var.f315130m;
                if (f16 != 2.1474836E9f) {
                    layoutParams.width = (int) f16;
                }
                float f17 = d0Var.f315131n;
                if (f17 != 2.1474836E9f) {
                    layoutParams.height = (int) f17;
                }
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    int iQ = q();
                    if (iQ != 0) {
                        layoutParams2.gravity = iQ;
                    }
                } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams;
                    int iQ2 = q();
                    if (iQ2 != 0) {
                        layoutParams3.gravity = iQ2;
                    }
                }
                this.f155313n.setLayoutParams(layoutParams);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBaseComponent", this + " has no layoutParams in container " + this.f155314o, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return null;
    }

    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Sns.AdLandingPageBaseComponent", "for component reuse, subclass must implement this method", null);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }

    public int l() {
        SnsMethodCalculate.markStartTimeMs("getComponentType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        nx3.d0 d0Var = this.f155307e;
        if (d0Var == null) {
            SnsMethodCalculate.markEndTimeMs("getComponentType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return 0;
        }
        int i16 = d0Var.f315125e;
        SnsMethodCalculate.markEndTimeMs("getComponentType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return i16;
    }

    public nx3.d0 m() {
        SnsMethodCalculate.markStartTimeMs("getComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        nx3.d0 d0Var = this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return d0Var;
    }

    public View o() {
        SnsMethodCalculate.markStartTimeMs("getContentView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        View view = this.f155313n;
        SnsMethodCalculate.markEndTimeMs("getContentView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return view;
    }

    public int p() {
        SnsMethodCalculate.markStartTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        int i16 = this.f155309g;
        SnsMethodCalculate.markEndTimeMs("getExposureCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return i16;
    }

    public int q() {
        SnsMethodCalculate.markStartTimeMs("getGravity", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        nx3.d0 d0Var = this.f155307e;
        int i16 = d0Var.f315138u;
        int i17 = i16 != 0 ? i16 != 1 ? i16 != 2 ? 0 : 80 : 16 : 48;
        int i18 = d0Var.f315139v;
        if (i18 == 0) {
            i17 |= 3;
        } else if (i18 == 1) {
            i17 |= 1;
        } else if (i18 == 2) {
            i17 |= 5;
        }
        SnsMethodCalculate.markEndTimeMs("getGravity", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return i17;
    }

    public int r() {
        SnsMethodCalculate.markStartTimeMs("getInScreenHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        int height = this.f155316q + this.f155317r;
        View viewV = v();
        int[] iArr = new int[2];
        viewV.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        int height2 = viewV.getHeight() + i16;
        if (i16 >= 0 && height2 <= height) {
            height = viewV.getHeight();
        } else if (i16 < 0 && height2 > 0 && height2 <= height) {
            height = height2;
        } else if (i16 >= 0 || height2 <= height) {
            height = (i16 >= height || height2 <= height) ? 0 : height - i16;
        }
        SnsMethodCalculate.markEndTimeMs("getInScreenHeight", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return height;
    }

    public nx3.n0 s() {
        SnsMethodCalculate.markStartTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        Context context = this.f155306d;
        if (context instanceof SnsAdNativeLandingPagesUI) {
            nx3.n0 n0VarR7 = ((SnsAdNativeLandingPagesUI) context).r7();
            SnsMethodCalculate.markEndTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return n0VarR7;
        }
        if (context instanceof VideoFullScreenActivity) {
            nx3.n0 n0VarK6 = ((VideoFullScreenActivity) context).K6();
            SnsMethodCalculate.markEndTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return n0VarK6;
        }
        nx3.n0 n0Var = new nx3.n0();
        SnsMethodCalculate.markEndTimeMs("getLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return n0Var;
    }

    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return Integer.MAX_VALUE;
    }

    public long u() {
        SnsMethodCalculate.markStartTimeMs("getStayTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        long j16 = this.f155311i;
        SnsMethodCalculate.markEndTimeMs("getStayTime", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return j16;
    }

    public final View v() {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        View view = this.f155313n;
        if (view != null) {
            SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return view;
        }
        SnsMethodCalculate.markStartTimeMs("inflateLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (this.f155313n != null) {
            SnsMethodCalculate.markEndTimeMs("inflateLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        } else {
            int iT = t();
            ViewGroup viewGroup = this.f155314o;
            if (iT != Integer.MAX_VALUE) {
                this.f155313n = ((LayoutInflater) this.f155306d.getSystemService("layout_inflater")).inflate(iT, viewGroup, false);
            } else {
                View viewI = i();
                this.f155313n = viewI;
                if (viewI != null && viewI.getLayoutParams() == null) {
                    viewGroup.addView(this.f155313n);
                    ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
                    viewGroup.removeView(this.f155313n);
                    this.f155313n.setLayoutParams(layoutParams);
                }
            }
            if (this.f155313n == null) {
                IllegalStateException illegalStateException = new IllegalStateException("implement getLayout() or customLayout() to get a valid root view");
                SnsMethodCalculate.markEndTimeMs("inflateLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
                throw illegalStateException;
            }
            SnsMethodCalculate.markEndTimeMs("inflateLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        }
        g();
        j();
        D();
        f();
        View view2 = this.f155313n;
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return view2;
    }

    public Object w() {
        SnsMethodCalculate.markStartTimeMs("getWrapInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        try {
            nx3.d0 d0Var = this.f155307e;
            SnsMethodCalculate.markEndTimeMs("getWrapInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return d0Var;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getWrapInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return null;
        }
    }

    public String x() {
        SnsMethodCalculate.markStartTimeMs("getcId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        String str = this.f155307e.f315124d;
        SnsMethodCalculate.markEndTimeMs("getcId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return str;
    }

    public boolean y() {
        SnsMethodCalculate.markStartTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        if (r() >= Math.min(v().getHeight() >>> 1, this.f155316q >>> 1)) {
            SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        return false;
    }

    public void z() {
        SnsMethodCalculate.markStartTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
        SnsMethodCalculate.markEndTimeMs("restoreToOriginState", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBaseComponent");
    }
}
