package y51;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f430010d;

    public b(i iVar) {
        this.f430010d = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        i iVar = this.f430010d;
        if (iVar.f430025g == null) {
            m2.e("MicroMsg.HCEActivityMgr", "jumpNFCSetting mHceActivity is null", null);
        } else {
            ue.h.a(iVar.f430025g).j(new Intent("android.settings.NFC_SETTINGS"), new e(iVar));
        }
    }
}
