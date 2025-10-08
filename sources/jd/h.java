package jd;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import ue.a0;

/* loaded from: classes8.dex */
public class h extends u2 {
    public p5 V;
    public String W;

    public h(Context context, g3 g3Var) {
        super(context, g3Var);
        setForceDisableMeasureCache(true);
        m2.j("MicroMsg.WAGamePage", "hy: WAGamePage on create", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void C(long j16, String str, qd qdVar) {
        this.W = str;
        this.V.n1(j16, str, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void E() {
        getCurrentUrl();
        this.V.p1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void F() {
        getCurrentUrl();
        this.V.s1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void G() {
        getCurrentUrl();
        K();
        setVisibility(0);
        setEnableGesture(this.V.l1());
        this.V.u1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void O(String str, p5 p5Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 getCurrentPageView() {
        return this.V;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public String getCurrentUrl() {
        return this.W;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void k() {
        this.V.F();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public View l() {
        if (this.V == null) {
            p5 p5VarP = getContainer().p(this.W);
            this.V = p5VarP;
            p5VarP.W = this;
            String currentUrl = getCurrentUrl();
            p5VarP.D = a0.a(currentUrl);
            p5VarP.E = currentUrl;
        }
        return this.V.F;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public boolean o(long j16, String str, qd qdVar, JSONObject jSONObject) {
        throw new UnsupportedOperationException();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void s(String str, String str2, int[] iArr) {
        this.V.e(str, str2, 0);
    }

    public void setCurrentUrl(String str) {
        this.W = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void setInitialUrl(String str) {
        this.W = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 w(int i16, boolean z16) {
        if (this.V.getComponentId() == i16) {
            return this.V;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public boolean y(String str) {
        return true;
    }
}
