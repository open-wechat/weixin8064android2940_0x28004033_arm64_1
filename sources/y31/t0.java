package y31;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.bb;

/* loaded from: classes4.dex */
public class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bb f429039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f429040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f429041f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f429042g;

    public t0(y0 y0Var, bb bbVar, p5 p5Var, int i16) {
        this.f429042g = y0Var;
        this.f429039d = bbVar;
        this.f429040e = p5Var;
        this.f429041f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/autofill/JsApiRequestAuthUserAutoFillData$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "showAlertImplNew, rejectButton", null);
        bb bbVar = this.f429039d;
        bbVar.f395410f = false;
        y0 y0Var = this.f429042g;
        String strO = y0Var.o("cancel");
        int i16 = this.f429041f;
        p5 p5Var = this.f429040e;
        p5Var.a(i16, strO);
        y0.C(y0Var, p5Var, bbVar);
        k1 k1Var = y0Var.f429066g;
        if (k1Var != null) {
            k1Var.dismiss();
            y0Var.f429066g = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/autofill/JsApiRequestAuthUserAutoFillData$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
