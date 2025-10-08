package um3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374368d;

    public l0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374368d = rtosWatchLoginUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$switchStatusView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RtosWatchLoginUI.f149253J;
        RtosWatchLoginUI rtosWatchLoginUI = this.f374368d;
        rtosWatchLoginUI.getClass();
        m2.j("MicroMsg.Rtos.RtosWatchLoginUI", "jump to scan UI", null);
        Intent intent = new Intent();
        intent.setClassName(rtosWatchLoginUI, "com.tencent.mm.plugin.scanner.ui.BaseScanUI");
        intent.putExtra("key_enable_multi_code", true);
        intent.putExtra("key_scan_goods_enable_dynamic_wording", true);
        intent.putExtra("key_enable_scan_code_product_merge", true);
        intent.putExtra("key_check_camera_using", true);
        intent.putExtra("key_scan_report_enter_scene", 19);
        intent.addFlags(67108864);
        AppCompatActivity context = rtosWatchLoginUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI", "jumpToScan", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI", "jumpToScan", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        rtosWatchLoginUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$switchStatusView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
