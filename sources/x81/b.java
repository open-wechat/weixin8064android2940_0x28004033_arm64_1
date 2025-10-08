package x81;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.y;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.f0;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.jsapi.i;
import com.tencent.mm.plugin.appbrand.jsapi.k;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.jsapi.re;
import com.tencent.mm.plugin.appbrand.jsapi.s;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.p5;
import wd1.g2;

/* loaded from: classes8.dex */
public class b extends LinearLayout implements t {

    /* renamed from: h */
    public static volatile int f421448h;

    /* renamed from: d */
    public final p5 f421449d;

    /* renamed from: e */
    public LinearLayout f421450e;

    /* renamed from: f */
    public final Runnable f421451f;

    /* renamed from: g */
    public ba f421452g;

    public b(Context context, p5 p5Var) {
        super(context);
        this.f421451f = new a(this);
        this.f421449d = p5Var;
        this.f421450e = this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void A(x xVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public uc.b B(Class cls) {
        return this.f421449d.B(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void a(int i16, String str) {
        this.f421449d.a(i16, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public f0 b(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean c(String str, c0 c0Var) {
        return this.f421449d.c(str, c0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void d(String str, String str2, int[] iArr) {
        this.f421449d.e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void e(String str, String str2, int i16) {
        this.f421449d.e(str, str2, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void f(w wVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void g(String str, String str2) {
        this.f421449d.e(str, str2, 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public String getAppId() {
        return this.f421449d.getAppId();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public r11.b getAppState() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public /* bridge */ /* synthetic */ xd5.a getAsyncHandler() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public int getComponentId() {
        return hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public View getContentView() {
        return this.f421450e;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g2 getDialogContainer() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public t1 getFileSystem() {
        return null;
    }

    public s getGlobalCustomViewContainer() {
        if (getRuntime().f70485u1 != null) {
            return getRuntime().f70485u1;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public k getInterceptor() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public /* bridge */ /* synthetic */ re getInvokeCostManager() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    /* renamed from: getJsRuntime */
    public com.tencent.mm.plugin.appbrand.jsruntime.t getF139120e() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public /* bridge */ /* synthetic */ y getLifecycleOwner() {
        return null;
    }

    public FrameLayout getPageArea() {
        return null;
    }

    public int getRootContainerViewId() {
        return f421448h;
    }

    public AppBrandRuntime getRuntime() {
        return this.f421449d.getRuntime();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean isRunning() {
        return (getRuntime() == null || getRuntime().q0()) ? false : true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void j(m5 m5Var, int[] iArr) {
        m5Var.q(this.f421449d, getComponentId()).m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void k(Runnable runnable, long j16) {
        this.f421449d.k(runnable, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void l(x xVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public g0 m(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void n(w wVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public boolean o(g0 g0Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void p(Runnable runnable) {
        this.f421449d.p(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public s q(boolean z16) {
        return z16 ? getGlobalCustomViewContainer() : getCustomViewContainer();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void r(v vVar) {
    }

    public void setEvalInterceptor(i iVar) {
    }

    public void setInterceptor(k kVar) {
    }

    public void setRootContainerViewId(int i16) {
        f421448h = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.l
    public void w(m5 m5Var) {
        this.f421449d.e(m5Var.k(), m5Var.o(), 0);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void x(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public boolean y() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.t
    public ba getCustomViewContainer() {
        ba baVar = this.f421452g;
        if (baVar != null) {
            return baVar;
        }
        if (!(getContentView() instanceof ViewGroup)) {
            return null;
        }
        ba baVar2 = new ba((ViewGroup) getContentView());
        this.f421452g = baVar2;
        return baVar2;
    }
}
