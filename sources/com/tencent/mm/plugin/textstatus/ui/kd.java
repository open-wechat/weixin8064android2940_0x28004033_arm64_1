package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes3.dex */
public final class kd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164123d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f164123d.getIntent().getBooleanExtra("KEY_NOTIFY_RED_DOT", false));
    }
}
