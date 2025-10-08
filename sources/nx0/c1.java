package nx0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class c1 implements mx0.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mx0.w f315014a;

    public c1(mx0.w wVar) {
        this.f315014a = wVar;
    }

    @Override // mx0.w
    public void a(mx0.i0 i0Var) {
        mx0.u uVar;
        StringBuilder sb6 = new StringBuilder("getContact finish! contact: ");
        sb6.append((i0Var == null || (uVar = i0Var.f307452d) == null) ? null : ((g0) uVar).field_username);
        m2.j("MicroMsg.OpenIMKefuGetContactService", sb6.toString(), null);
        mx0.w wVar = this.f315014a;
        if (wVar != null) {
            wVar.a(i0Var);
        }
    }

    @Override // mx0.w
    public void b(String str) {
        mx0.w wVar = this.f315014a;
        if (wVar != null) {
            wVar.b(str);
        }
    }
}
