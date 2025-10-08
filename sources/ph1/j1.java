package ph1;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WindowManager f327222d;

    /* renamed from: e */
    public final /* synthetic */ View f327223e;

    public j1(WindowManager windowManager, View view) {
        this.f327222d = windowManager;
        this.f327223e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/RoamFloatWindowHelper$showImpl$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.RoamFloatWindowHelper", "On button clicked, remove current float window", null);
        this.f327222d.removeView(this.f327223e);
        k1.f327231b = null;
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/RoamFloatWindowHelper$showImpl$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
