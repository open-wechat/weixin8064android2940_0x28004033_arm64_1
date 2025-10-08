package s72;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f353498d;

    public y4(c5 c5Var) {
        this.f353498d = c5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveIndependentExpController$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_FEED_ENTER_CLICK_AREA", 2);
        v42.g gVar = (v42.g) this.f353498d.B3(v42.g.class);
        if (gVar != null) {
            kotlin.jvm.internal.o.d(view);
            ((v32.o) gVar).M3(view, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveIndependentExpController$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
