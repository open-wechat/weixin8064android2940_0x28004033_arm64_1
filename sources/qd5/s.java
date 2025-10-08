package qd5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f335781d;

    /* renamed from: e */
    public final /* synthetic */ CharSequence f335782e;

    /* renamed from: f */
    public final /* synthetic */ x f335783f;

    public s(x xVar, int i16, CharSequence charSequence) {
        this.f335783f = xVar;
        this.f335781d = i16;
        this.f335782e = charSequence;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f335783f.f335798c.f335804h != null) {
            CharSequence charSequence = this.f335782e;
            m2.j("MicroMsg.SoterControllerFingerprint", "hy: mp on authen help errCode: %d, errMsg:%s", Integer.valueOf(this.f335781d), charSequence == null ? "unknown error" : charSequence.toString());
        }
    }
}
