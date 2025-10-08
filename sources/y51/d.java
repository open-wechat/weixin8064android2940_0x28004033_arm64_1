package y51;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ i f430012d;

    public d(i iVar) {
        this.f430012d = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.HCEActivityMgr", "cancel by pressing back", null);
        this.f430012d.e(13001, "system NFC switch not opened");
    }
}
