package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes3.dex */
public final class gd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164004d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f164004d.getIntent().getIntExtra("KEY_BTN_STYLE", 0));
    }
}
