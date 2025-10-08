package km3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f291492d;

    public f(n nVar) {
        this.f291492d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f291492d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
