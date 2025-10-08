package um3;

import android.os.Build;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class i0 implements mm3.g {

    /* renamed from: a */
    public final /* synthetic */ RtosWatchLoginUI f374361a;

    public i0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374361a = rtosWatchLoginUI;
    }

    @Override // mm3.g
    public void a(int i16) {
        RtosWatchLoginUI rtosWatchLoginUI = this.f374361a;
        if (i16 != 0) {
            m2.e("MicroMsg.Rtos.RtosWatchLoginUI", "onSoResCheck Fail", null);
            rtosWatchLoginUI.I.sendEmptyMessage(1002);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "onSoResCheck success", null);
        rtosWatchLoginUI.I.removeMessages(1001);
        rtosWatchLoginUI.I.sendEmptyMessage(1003);
        if (Build.VERSION.SDK_INT < 31) {
            rtosWatchLoginUI.N6();
            return;
        }
        boolean z16 = u3.j.a(rtosWatchLoginUI, "android.permission.BLUETOOTH_SCAN") == 0;
        boolean z17 = u3.j.a(rtosWatchLoginUI, "android.permission.BLUETOOTH_ADVERTISE") == 0;
        boolean z18 = u3.j.a(rtosWatchLoginUI, "android.permission.BLUETOOTH_CONNECT") == 0;
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "SDK_INT >= 31 hasScan:" + z16 + " hasAdvertise:" + z17 + " hasConnect:" + z18, null);
        if (u3.j.a(rtosWatchLoginUI, "android.permission.BLUETOOTH_CONNECT") != 0) {
            m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "request BLUETOOTH_CONNECT", null);
            RtosWatchLoginUI rtosWatchLoginUI2 = this.f374361a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8848);
            arrayList.add(new String[]{"android.permission.BLUETOOTH_CONNECT"});
            Collections.reverse(arrayList);
            ie0.a.d(rtosWatchLoginUI2, arrayList.toArray(), "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$startCheckSoRes$1", "onSoResCheck", "(I)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
            rtosWatchLoginUI2.requestPermissions((String[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(rtosWatchLoginUI2, "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$startCheckSoRes$1", "onSoResCheck", "(I)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
            return;
        }
        if (!z16 || !z17 || !z18) {
            rtosWatchLoginUI.N6();
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "still need to request BLUETOOTH_CONNECT", null);
        RtosWatchLoginUI rtosWatchLoginUI3 = this.f374361a;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8848);
        arrayList2.add(new String[]{"android.permission.BLUETOOTH_CONNECT"});
        Collections.reverse(arrayList2);
        ie0.a.d(rtosWatchLoginUI3, arrayList2.toArray(), "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$startCheckSoRes$1", "onSoResCheck", "(I)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
        rtosWatchLoginUI3.requestPermissions((String[]) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.f(rtosWatchLoginUI3, "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$startCheckSoRes$1", "onSoResCheck", "(I)V", "Undefined", "requestPermissions", "([Ljava/lang/String;I)V");
    }

    @Override // mm3.g
    public void b(int i16) {
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "so download progress " + i16, null);
        RtosWatchLoginUI rtosWatchLoginUI = this.f374361a;
        rtosWatchLoginUI.I.postUI(new n0(rtosWatchLoginUI, i16));
    }
}
