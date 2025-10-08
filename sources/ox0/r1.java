package ox0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class r1 implements mx0.w {

    /* renamed from: a */
    public final /* synthetic */ mx0.h0 f322954a;

    /* renamed from: b */
    public final /* synthetic */ mx0.w f322955b;

    public r1(mx0.h0 h0Var, mx0.w wVar) {
        this.f322954a = h0Var;
        this.f322955b = wVar;
    }

    @Override // mx0.w
    public void a(mx0.i0 i0Var) {
        String str = null;
        mx0.u uVar = i0Var != null ? i0Var.f307452d : null;
        Object[] objArr = new Object[3];
        mx0.h0 h0Var = this.f322954a;
        objArr[0] = h0Var.f307443c;
        objArr[1] = h0Var.f307442b;
        if (uVar != null) {
            nx0.g0 g0Var = (nx0.g0) uVar;
            str = "username:" + g0Var.field_username + " nick:" + g0Var.field_nickname;
        }
        objArr[2] = str;
        m2.j("MicroMsg.OpenIMKefuService", "fetchContact username: %s, url: %s, contact: %s", objArr);
        mx0.w wVar = this.f322955b;
        if (wVar != null) {
            wVar.a(i0Var);
        }
    }

    @Override // mx0.w
    public void b(String str) {
        m2.j("MicroMsg.OpenIMKefuService", "fetchContact onTryFetch: %s", str);
        mx0.w wVar = this.f322955b;
        if (wVar != null) {
            wVar.b(str);
        }
    }
}
