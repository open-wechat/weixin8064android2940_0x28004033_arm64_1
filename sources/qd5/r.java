package qd5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f335777d;

    /* renamed from: e */
    public final /* synthetic */ CharSequence f335778e;

    /* renamed from: f */
    public final /* synthetic */ x f335779f;

    public r(x xVar, int i16, CharSequence charSequence) {
        this.f335779f = xVar;
        this.f335777d = i16;
        this.f335778e = charSequence;
    }

    @Override // java.lang.Runnable
    public void run() {
        nd5.d dVar = this.f335779f.f335798c.f335804h;
        if (dVar != null) {
            ((g14.g) dVar).getClass();
            m2.e("MicroMsg.SoterControllerFingerprint", "hy: on mp authen error errCode: %d, errMsg: %s", Integer.valueOf(this.f335777d), this.f335778e);
        }
    }
}
