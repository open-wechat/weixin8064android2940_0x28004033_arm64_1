package um3;

import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes10.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374389d;

    public z(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374389d = rtosWatchLoginUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RtosWatchLoginUI.f149253J;
        RtosWatchLoginUI rtosWatchLoginUI = this.f374389d;
        rtosWatchLoginUI.getClass();
        j1.u().d().x(y2.USERINOF_WATCH_READ_PRIVACY_BOOLEAN_SYNC, Boolean.TRUE);
        rtosWatchLoginUI.I.postUI(new e0(rtosWatchLoginUI));
        if (x8.K0(rtosWatchLoginUI.f149266t)) {
            m2.s("MicroMsg.Rtos.RtosWatchLoginUI", "mac address is empty", null);
        } else {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182653e, new IPCVoid(), om3.f.class, new n(rtosWatchLoginUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
