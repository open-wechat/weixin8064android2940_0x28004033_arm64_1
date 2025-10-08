package cb2;

import android.view.View;
import java.util.ArrayList;
import md2.k4;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f21756d;

    public k(l lVar) {
        this.f21756d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/focus/FinderLiveMicFocusVideoCoverWidget$showContent$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (k4.f304092a.A1()) {
            this.f21756d.K();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/focus/FinderLiveMicFocusVideoCoverWidget$showContent$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
