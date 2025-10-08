package ce2;

import android.view.View;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f23237d;

    public w(z zVar) {
        this.f23237d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveRehearsalWhiteListUIC$initLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f23237d;
        ((tc) zVar.D3()).f196675a = new v(zVar);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/state/FinderLiveRehearsalWhiteListUIC$initLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
