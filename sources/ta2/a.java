package ta2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f362834d;

    public a(c cVar) {
        this.f362834d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/voiceroom/view/FinderLiveVoiceRoomEditItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f362834d;
        cVar.b(!cVar.f362838a.isSelected());
        l92.a aVar = cVar.f362843f;
        if (aVar != null) {
            cVar.f362839b.invoke(Integer.valueOf(aVar.f296807b.f296835e), cVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/voiceroom/view/FinderLiveVoiceRoomEditItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
