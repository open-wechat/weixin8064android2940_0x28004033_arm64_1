package g01;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.security.ui.SafeDeviceListPreference;
import rg0.j1;

/* loaded from: classes10.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ d01.e f234553d;

    /* renamed from: e */
    public final /* synthetic */ x f234554e;

    public w(x xVar, d01.e eVar) {
        this.f234554e = xVar;
        this.f234553d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f234553d);
        SafeDeviceListPreference safeDeviceListPreference = this.f234554e.f234555d;
        safeDeviceListPreference.getClass();
        j1.d().s(362, safeDeviceListPreference);
    }
}
