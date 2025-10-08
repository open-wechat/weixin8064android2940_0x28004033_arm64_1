package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AuthorizationDetailUI authorizationDetailUI) {
        super(0);
        this.f163095d = authorizationDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return rn0.q.u(this.f163095d.getIntent().getStringExtra("intent_extra_msg_content"));
    }
}
