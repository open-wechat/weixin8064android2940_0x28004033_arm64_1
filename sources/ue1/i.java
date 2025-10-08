package ue1;

import android.view.View;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import te1.t;
import wq4.p27;
import wq4.q27;

/* loaded from: classes13.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f372568d;

    public i(m mVar) {
        this.f372568d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow$show$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m window = this.f372568d;
        a aVar = window.f372584i;
        if (aVar != null) {
            kotlin.jvm.internal.o.g(window, "window");
            m2.j("MicroMsg.WMPFVoip.WMPFVoipCallInManager", "click reject button", null);
            t tVar = t.f363833a;
            String roomId = ((te1.g) aVar).f363814b.f363803b;
            kotlin.jvm.internal.o.g(roomId, "roomId");
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            p27 p27Var = new p27();
            p27Var.f407017e = 4;
            p27Var.f407016d = roomId;
            lVar.f66574a = p27Var;
            lVar.f66575b = new q27();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaruntime/updatenativevoiproomstatus";
            lVar.f66577d = 5036;
            c3.d(lVar.a(), se1.a.f354985d, true);
            tVar.c();
            tVar.d();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow$show$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
