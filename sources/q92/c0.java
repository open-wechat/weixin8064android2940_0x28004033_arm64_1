package q92;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import r82.o2;

/* loaded from: classes3.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f333897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ka2.w f333898e;

    public c0(l0 l0Var, ka2.w wVar) {
        this.f333897d = l0Var;
        this.f333898e = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f333897d.A().l(2);
        n92.b bVarB = this.f333898e.b();
        if (bVarB != null) {
            ((o2) bVarB).l4();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/core/VoiceRoomCoverLogicCore$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
