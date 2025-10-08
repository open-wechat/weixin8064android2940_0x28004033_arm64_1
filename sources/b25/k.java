package b25;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f11411d;

    public k(t tVar) {
        this.f11411d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l43.k kVar;
        a53.m mVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f11411d;
        l43.r rVar = tVar.f295706m;
        if (rVar != null && (kVar = rVar.f295711a) != null && (mVar = (a53.m) tVar.D(a53.m.class)) != null) {
            mVar.L(kVar, tVar.f308680s);
        }
        ie0.a.h(this, "com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$attach$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
