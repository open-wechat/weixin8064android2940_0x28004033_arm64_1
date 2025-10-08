package g11;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.od;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public final class b implements rd1.k0 {

    /* renamed from: d */
    public final rd1.b f234985d;

    /* renamed from: e */
    public final AppBrandRuntime f234986e;

    /* renamed from: f */
    public final cb1.i f234987f;

    public b(Context context, AppBrandRuntime appBrandRuntime) {
        Context context2;
        od odVarV;
        kotlin.jvm.internal.o.g(context, "context");
        rd1.b bVar = new rd1.b(context);
        this.f234985d = bVar;
        this.f234986e = appBrandRuntime;
        View viewFindViewById = bVar.findViewById(R.id.em9);
        kotlin.jvm.internal.o.d(viewFindViewById);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        viewGroup.removeAllViews();
        if (appBrandRuntime == null || (odVarV = appBrandRuntime.V()) == null || (context2 = odVarV.b(a3.f181960a, cb1.i.class)) == null) {
            context2 = bVar.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
        }
        cb1.i iVar = new cb1.i(context2);
        this.f234987f = iVar;
        viewGroup.addView(iVar, new FrameLayout.LayoutParams(-2, -2, 8388629));
        bVar.setCapsuleBarInteractionDelegate(new a(this));
    }

    public void a(boolean z16, rd1.h0 h0Var) {
        this.f234985d.l(z16, h0Var);
    }

    @Override // rd1.k0
    public View getActionView() {
        return this.f234985d.getActionView();
    }

    @Override // rd1.k0
    /* renamed from: getBackgroundColor */
    public int getF344425d() {
        return this.f234985d.getF344425d();
    }

    @Override // rd1.k0
    public void setBackButtonClickListener(View.OnClickListener onClickListener) {
        this.f234985d.setBackButtonClickListener(onClickListener);
    }

    @Override // rd1.k0
    public void setBackgroundColor(int i16) {
        this.f234985d.setBackgroundColor(i16);
    }

    @Override // rd1.k0
    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        this.f234985d.setCloseButtonClickListener(onClickListener);
    }

    @Override // rd1.k0
    public void setForegroundColor(int i16) {
        this.f234985d.setForegroundColor(i16);
    }

    @Override // rd1.k0
    public void setForegroundStyle(String str) {
        this.f234985d.setForegroundStyle(str);
    }

    @Override // rd1.k0
    public void setLoadingIconVisibility(boolean z16) {
        this.f234985d.setLoadingIconVisibility(z16);
    }

    @Override // rd1.k0
    public void setMainTitle(CharSequence charSequence) {
        this.f234985d.setMainTitle(charSequence);
    }

    @Override // rd1.k0
    public void setNavHidden(boolean z16) {
        this.f234985d.setNavHidden(z16);
    }
}
