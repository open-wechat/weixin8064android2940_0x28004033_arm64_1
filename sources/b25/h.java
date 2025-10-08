package b25;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f11401d;

    public h(t tVar) {
        this.f11401d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.X(this.f11401d, a53.q.f1250e);
        ie0.a.h(this, "com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
