package g14;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class j implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ m f235121d;

    public j(m mVar) {
        this.f235121d = mVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.SoterControllerFingerprint", "hy: user cancelled auth", null);
        this.f235121d.a();
    }
}
