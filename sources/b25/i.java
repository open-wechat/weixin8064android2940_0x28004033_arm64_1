package b25;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f11407d;

    public i(t tVar) {
        this.f11407d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.X(this.f11407d, a53.q.f1256n);
        ie0.a.h(this, "com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
