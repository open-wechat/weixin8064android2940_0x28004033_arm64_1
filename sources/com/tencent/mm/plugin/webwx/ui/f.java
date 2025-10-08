package com.tencent.mm.plugin.webwx.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes3.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177813d;

    public f(ExtDeviceWXLoginUI extDeviceWXLoginUI) {
        this.f177813d = extDeviceWXLoginUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExtDeviceWXLoginUI extDeviceWXLoginUI = this.f177813d;
        if (extDeviceWXLoginUI.B.isChecked()) {
            extDeviceWXLoginUI.B.setChecked(!r9.isChecked());
        } else {
            AppCompatActivity context = extDeviceWXLoginUI.getContext();
            String str = extDeviceWXLoginUI.f177772g;
            String string = extDeviceWXLoginUI.getContext().getString(R.string.l7p);
            boolean z16 = x8.f182599a;
            if (str != null) {
                string = str;
            }
            e1.z(context, string, extDeviceWXLoginUI.getContext().getString(R.string.l7r), extDeviceWXLoginUI.getContext().getString(R.string.l7q), extDeviceWXLoginUI.getContext().getString(R.string.f46319sg), new d(this), new e(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/ExtDeviceWXLoginUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
