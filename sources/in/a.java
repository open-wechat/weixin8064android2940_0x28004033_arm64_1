package in;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f271124d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bn4.b f271125e;

    public a(String str, bn4.b bVar) {
        this.f271124d = str;
        this.f271125e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strP;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingAppBrandNativeView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        String str = this.f271124d;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        bn4.b bVar = this.f271125e;
        zm4.d dVar = (zm4.d) bVar.getCustom(bVar.f17155e + 38);
        if (dVar == null || (strP = dVar.p()) == null) {
            strP = "";
        }
        jxVar.f213337b = strP;
        startAppBrandUIFromOuterEvent.e();
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingAppBrandNativeView$onUpdateViewModel$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
