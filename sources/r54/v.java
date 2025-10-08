package r54;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342598d;

    public v(a0 a0Var) {
        this.f342598d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f342598d.K();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/logic/BaseProfileLoadLogic$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
