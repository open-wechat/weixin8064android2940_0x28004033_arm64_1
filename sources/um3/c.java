package um3;

import android.view.View;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final c f374340d = new c();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l3.Pa().R0(new tm3.a());
        tm3.a aVar = new tm3.a();
        aVar.field_orderIndex = 3;
        aVar.field_quickMsg = "\u7a0d\u540e\u56de\u590d";
        l3.Pa().R0(aVar);
        tm3.a aVar2 = new tm3.a();
        aVar2.field_quickMsg = "\u7a0d\u540e";
        l3.Pa().R0(aVar2);
        tm3.a aVar3 = new tm3.a();
        aVar3.field_orderIndex = 1;
        aVar3.field_quickMsg = "\u7a0d\u540e\u56de\u590d1";
        l3.Pa().R0(aVar3);
        tm3.a aVar4 = new tm3.a();
        aVar4.field_orderIndex = 2;
        aVar4.field_quickMsg = "\u7a0d\u540e\u56de\u590d2";
        l3.Pa().R0(aVar4);
        ArrayList arrayListG0 = l3.Pa().G0();
        if (!arrayListG0.isEmpty()) {
            Iterator it = arrayListG0.iterator();
            while (it.hasNext()) {
                m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", ((tm3.a) it.next()).toString(), null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
