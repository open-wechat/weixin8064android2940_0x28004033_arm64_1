package y51;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f430011d;

    public c(i iVar) {
        this.f430011d = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.HCEActivityMgr", "user click cancel button of NFC tips dialog.", null);
        this.f430011d.e(13001, "system NFC switch not opened");
    }
}
