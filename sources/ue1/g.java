package ue1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import te1.t;

/* loaded from: classes13.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f372566d;

    public g(m mVar) {
        this.f372566d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow$show$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m window = this.f372566d;
        a aVar = window.f372584i;
        if (aVar != null) {
            kotlin.jvm.internal.o.g(window, "window");
            m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "click window", null);
            t tVar = t.f363833a;
            Context context = ((te1.g) aVar).f363813a;
            kotlin.jvm.internal.o.f(context, "$context");
            tVar.c();
            tVar.b(context, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow$show$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
