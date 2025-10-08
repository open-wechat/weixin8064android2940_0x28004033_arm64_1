package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class n3 implements mx0.w {

    /* renamed from: a */
    public final /* synthetic */ p3 f187807a;

    /* renamed from: b */
    public final /* synthetic */ String f187808b;

    public n3(l3 l3Var, p3 p3Var, String str) {
        this.f187807a = p3Var;
        this.f187808b = str;
    }

    @Override // mx0.w
    public void a(mx0.i0 i0Var) {
        mx0.u uVar;
        p3 p3Var = this.f187807a;
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterToolbarComponent", "fetchToolbarDslForOpenIMKeFu, fetchContact error, result is null.", null);
            if (p3Var != null) {
                ((m3) p3Var).a(null);
                return;
            }
            return;
        }
        if (i0Var.f307450b == 0 && i0Var.f307451c == null && (uVar = i0Var.f307452d) != null) {
            String str = ((nx0.g0) uVar).field_kefuToolsInfo;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterToolbarComponent", "fetchToolbarDslForOpenIMKeFu, fetchContact finished, username: " + this.f187808b + ", DSL: " + str, null);
            if (p3Var != null) {
                mx0.u uVar2 = i0Var.f307452d;
                ((m3) p3Var).a(new q3(uVar2 instanceof nx0.g0 ? (nx0.g0) uVar2 : null, str));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterToolbarComponent", "fetchToolbarDslForOpenIMKeFu, fetchContact error, errorCode: " + i0Var.f307450b + ", errorType: " + i0Var.f307449a + ", errorMsg: " + i0Var.f307451c + ", contact: " + i0Var.f307452d, null);
        if (p3Var != null) {
            ((m3) p3Var).a(null);
        }
    }

    @Override // mx0.w
    public void b(String str) {
    }
}
