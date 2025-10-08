package k14;

import com.tencent.mm.sdk.platformtools.m2;
import gd5.s;
import java.security.Signature;
import java.security.SignatureException;

/* loaded from: classes15.dex */
public class m extends ed5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Signature f285615a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f285616b;

    public m(n nVar, Signature signature) {
        this.f285616b = nVar;
        this.f285615a = signature;
    }

    @Override // ed5.c
    public void a() {
    }

    @Override // ed5.c
    public void b(int i16, CharSequence charSequence) {
        m2.j("MicroMsg.SoterTestUI", "hy: onAuthenticationError", null);
    }

    @Override // ed5.c
    public void c() {
        m2.j("MicroMsg.SoterTestUI", "hy: onAuthenticationFailed", null);
    }

    @Override // ed5.c
    public void d(int i16, CharSequence charSequence) {
        m2.j("MicroMsg.SoterTestUI", "hy: onAuthenticationHelp", null);
    }

    @Override // ed5.c
    public void e(ed5.d dVar) throws SignatureException {
        Signature signature = this.f285615a;
        m2.j("MicroMsg.SoterTestUI", "hy: onAuthenticationSucceeded", null);
        try {
            signature.update("challenge".getBytes());
            s sVarA = dd5.a.a(signature.sign());
            this.f285616b.f285617d.f161878p.setText(sVarA == null ? "not pass: exception occurs" : sVarA.toString());
        } catch (SignatureException e16) {
            m2.e("MicroMsg.SoterTestUI", "hy: occurred exception when sign: " + e16.toString(), null);
        }
    }
}
