package b25;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f11409d;

    public j(t tVar) {
        this.f11409d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t.X(this.f11409d, a53.q.f1251f);
        ie0.a.h(this, "com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
