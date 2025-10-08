package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f169318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f169319e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jj0.c f169320f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, String str, jj0.c cVar) {
        super(0);
        this.f169318d = c0Var;
        this.f169319e = str;
        this.f169320f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f169318d;
        c0Var.f169325a.b(new sj0.a(this.f169319e), c0Var.f169326b, new a0(this.f169320f));
        return oh5.f0.f319900a;
    }
}
