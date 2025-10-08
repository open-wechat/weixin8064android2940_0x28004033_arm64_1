package ix2;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f274942d;

    public j(m mVar) {
        this.f274942d = mVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m mVar = this.f274942d;
        m.a(mVar, false, 0, 0, 0);
        o9.i iVar = mVar.f274947d;
        if (iVar != null) {
            iVar.dismiss();
        }
    }
}
