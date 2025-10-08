package mi4;

import android.view.View;
import java.util.ArrayList;
import ji4.o0;

/* loaded from: classes9.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f305563d;

    public d(e eVar) {
        this.f305563d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/global/view/FTSGlobalTeachSettingButton$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f305563d;
        eVar.f305564b.a();
        ((o0) eVar.f305564b.f290475b).f();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/global/view/FTSGlobalTeachSettingButton$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
