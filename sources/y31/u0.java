package y31;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f429044d;

    public u0(y0 y0Var, p5 p5Var) {
        this.f429044d = p5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/autofill/JsApiRequestAuthUserAutoFillData$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "do know the auth auto fill data protocol", null);
        p5 p5Var = this.f429044d;
        String str = p5Var.getF139119d().getString(R.string.f46024ji) + "" + k2.d();
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "do open url:" + str, null);
        ((q1) p5Var.B(q1.class)).B(p5Var.getF139119d(), str, "", null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/autofill/JsApiRequestAuthUserAutoFillData$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
