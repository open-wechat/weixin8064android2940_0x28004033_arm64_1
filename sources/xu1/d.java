package xu1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class d implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e f427639d;

    public d(e eVar) {
        this.f427639d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        e eVar = this.f427639d;
        m2.j(eVar.f427642c, "CheckLensInfo: cancel loading", null);
        eVar.f427643d.dismiss();
        eVar.f427641b.a(false);
    }
}
