package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AuthorizationDetailUI authorizationDetailUI) {
        super(0);
        this.f163165d = authorizationDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f163165d.getIntent().getLongExtra("intent_extra_msg_svrid", 0L));
    }
}
