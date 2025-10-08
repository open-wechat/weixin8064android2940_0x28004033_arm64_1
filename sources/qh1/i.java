package qh1;

import android.content.Intent;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NewPcDeviceUI f336992e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f336993f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(boolean z16, NewPcDeviceUI newPcDeviceUI, ih1.d dVar) {
        super(0);
        this.f336991d = z16;
        this.f336992e = newPcDeviceUI;
        this.f336993f = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f336991d;
        NewPcDeviceUI newPcDeviceUI = this.f336992e;
        if (z16) {
            m2.j(newPcDeviceUI.f87350e, "Auto bind success.", null);
            Intent intent = new Intent(newPcDeviceUI.getContext(), (Class<?>) CreatePackageUI.class);
            intent.putExtra("deviceInfo", this.f336993f.c());
            newPcDeviceUI.finish();
            NewPcDeviceUI newPcDeviceUI2 = this.f336992e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(newPcDeviceUI2, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$tryBindDevice$1$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            newPcDeviceUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(newPcDeviceUI2, "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$tryBindDevice$1$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            m2.s(newPcDeviceUI.f87350e, "Auto bind failed.", null);
            newPcDeviceUI.f87352g = false;
            newPcDeviceUI.L6(newPcDeviceUI.f87353h);
            String string = newPcDeviceUI.getString(R.string.mxh);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Toast.makeText(newPcDeviceUI.getContext(), string, 1).show();
        }
        return f0.f319900a;
    }
}
