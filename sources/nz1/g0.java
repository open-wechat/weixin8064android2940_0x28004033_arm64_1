package nz1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.plugin.facedetect.ui.SettingsFacePrintManagerUI;
import ie0.a;
import java.util.ArrayList;
import nt0.w1;

/* loaded from: classes.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsFacePrintManagerUI f315560d;

    public g0(SettingsFacePrintManagerUI settingsFacePrintManagerUI) {
        this.f315560d = settingsFacePrintManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/facedetect/ui/SettingsFacePrintManagerUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsFacePrintManagerUI.f94555m;
        SettingsFacePrintManagerUI settingsFacePrintManagerUI = this.f315560d;
        settingsFacePrintManagerUI.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11390, 3);
        Intent intent = new Intent();
        intent.setClass(settingsFacePrintManagerUI, FaceDetectUI.class);
        intent.putExtra("k_need_signature", true);
        intent.putExtra("k_user_name", w1.c());
        intent.putExtra("k_purpose", 1);
        settingsFacePrintManagerUI.startActivityForResult(intent, 1);
        settingsFacePrintManagerUI.f94560i = false;
        a.h(this, "com/tencent/mm/plugin/facedetect/ui/SettingsFacePrintManagerUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
