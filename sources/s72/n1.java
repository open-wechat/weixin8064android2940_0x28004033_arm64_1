package s72;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f353145d;

    public n1(r1 r1Var) {
        this.f353145d = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertLoopPlayController$onFocusFeedCenter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("KEY_FEED_ENTER_CLICK_AREA", 3);
        v42.g gVar = (v42.g) this.f353145d.B3(v42.g.class);
        if (gVar != null) {
            kotlin.jvm.internal.o.d(view);
            ((v32.o) gVar).M3(view, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertLoopPlayController$onFocusFeedCenter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
