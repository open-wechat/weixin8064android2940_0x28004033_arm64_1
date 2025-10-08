package g01;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import rg0.j1;

/* loaded from: classes10.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d01.f f234546d;

    public o(MySafeDeviceListUI mySafeDeviceListUI, d01.f fVar) {
        this.f234546d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f234546d);
    }
}
