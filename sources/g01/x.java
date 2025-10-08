package g01;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.SafeDeviceListPreference;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SafeDeviceListPreference f234555d;

    public x(SafeDeviceListPreference safeDeviceListPreference) {
        this.f234555d = safeDeviceListPreference;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SafeDeviceListPreference safeDeviceListPreference = this.f234555d;
        safeDeviceListPreference.getClass();
        j1.d().a(362, safeDeviceListPreference);
        d01.e eVar = new d01.e(safeDeviceListPreference.L.field_uid);
        j1.d().g(eVar);
        Context context = safeDeviceListPreference.K;
        safeDeviceListPreference.N = e1.P(context, "", is4.a.r(context, R.string.f46577zr), true, true, new w(this, eVar));
    }
}
