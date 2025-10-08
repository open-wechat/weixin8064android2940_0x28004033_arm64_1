package y62;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class po implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f431491d;

    public po(to toVar) {
        this.f431491d = toVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveProductGiftController$setClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        to toVar = this.f431491d;
        toVar.W3(2);
        toVar.X3(true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveProductGiftController$setClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
