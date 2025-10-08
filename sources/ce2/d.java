package ce2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f23193d;

    /* renamed from: e */
    public final /* synthetic */ b f23194e;

    /* renamed from: f */
    public final /* synthetic */ int f23195f;

    public d(e eVar, b bVar, int i16) {
        this.f23193d = eVar;
        this.f23194e = bVar;
        this.f23195f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeModeSelectAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f23193d.f23198e;
        if (pVar != null) {
            pVar.invoke(this.f23194e, Integer.valueOf(this.f23195f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveChargeModeSelectAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
