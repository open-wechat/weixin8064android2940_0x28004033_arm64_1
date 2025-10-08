package y31;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.bb;

/* loaded from: classes4.dex */
public class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bb f429033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f429034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f429035f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f429036g;

    public s0(y0 y0Var, bb bbVar, p5 p5Var, int i16) {
        this.f429036g = y0Var;
        this.f429033d = bbVar;
        this.f429034e = p5Var;
        this.f429035f = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/autofill/JsApiRequestAuthUserAutoFillData$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.JsApiRequestAuthUserAutoFillData", "showAlertImplNew, acceptButton", null);
        bb bbVar = this.f429033d;
        bbVar.f395410f = true;
        y0 y0Var = this.f429036g;
        String strO = y0Var.o("ok");
        int i16 = this.f429035f;
        p5 p5Var = this.f429034e;
        p5Var.a(i16, strO);
        y0.C(y0Var, p5Var, bbVar);
        k1 k1Var = y0Var.f429066g;
        if (k1Var != null) {
            k1Var.dismiss();
            y0Var.f429066g = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/autofill/JsApiRequestAuthUserAutoFillData$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
