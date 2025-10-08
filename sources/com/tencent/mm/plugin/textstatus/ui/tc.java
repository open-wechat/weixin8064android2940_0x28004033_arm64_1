package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes4.dex */
public final class tc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusNewLabelUI f164362d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(TextStatusNewLabelUI textStatusNewLabelUI) {
        super(0);
        this.f164362d = textStatusNewLabelUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(!com.tencent.mm.sdk.platformtools.x8.K0(this.f164362d.getIntent().getStringExtra("KEY_EDIT_VISIBILITY_FEED_ID")));
    }
}
