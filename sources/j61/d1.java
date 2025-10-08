package j61;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f277489d;

    public d1(e1 e1Var) {
        this.f277489d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/page/JsApiSetNavigationBarRightButton$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p5 p5Var = this.f277489d.f277494a;
        m2.j("OnCustomRightButtonClickEvent", "OnCustomRightButtonClickEvent dispatch", null);
        fb1.f fVar = new fb1.f();
        fVar.u(p5Var.c1());
        fVar.m();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/page/JsApiSetNavigationBarRightButton$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
