package bf;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes8.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f15007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f15008e;

    public x1(c2 c2Var, Context context) {
        this.f15007d = c2Var;
        this.f15008e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StringBuilder sb6 = new StringBuilder("https://");
        sb6.append(w9.a(R.string.fy9));
        sb6.append("/mp/readtemplate?t=weapp/airplay_intro_tmpl&appid=");
        AppBrandRuntime appBrandRuntime = this.f15007d.f14877d;
        sb6.append(appBrandRuntime != null ? appBrandRuntime.f70470m : null);
        String url = sb6.toString();
        if (((u81.f) uc.f.a(u81.f.class)) != null) {
            Context context = this.f15008e;
            kotlin.jvm.internal.o.g(url, "url");
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.appbrand.jsapi.q1 q1Var = (com.tencent.mm.plugin.appbrand.jsapi.q1) uc.f.a(com.tencent.mm.plugin.appbrand.jsapi.q1.class);
            if (q1Var != null) {
                q1Var.B(context, url, "", null);
            }
        }
        di5.a aVar = this.f15007d.f14892v;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
