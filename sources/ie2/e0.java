package ie2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f269510d = new e0();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem$getView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Rb(25, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem$getView$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
