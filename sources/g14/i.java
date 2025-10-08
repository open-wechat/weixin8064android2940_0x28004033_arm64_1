package g14;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f235120d;

    public i(m mVar) {
        this.f235120d = mVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.SoterControllerFingerprint", "hy: user cancelled auth by click button", null);
        m mVar = this.f235120d;
        nd5.c cVar = mVar.f235126k;
        if (cVar != null) {
            gd5.h.e("Soter.SoterFingerprintCanceller", "soter: publishing cancellation. should publish: %b", Boolean.TRUE);
            if (cVar.f310509a.isCanceled()) {
                gd5.h.c("Soter.SoterFingerprintCanceller", "soter: cancellation signal already expired.", new Object[0]);
            } else {
                qd5.n.a().c(new nd5.a(cVar));
                qd5.n nVarA = qd5.n.a();
                nVarA.f335767b.postDelayed(new nd5.b(cVar), 350L);
            }
        }
        mVar.a();
    }
}
