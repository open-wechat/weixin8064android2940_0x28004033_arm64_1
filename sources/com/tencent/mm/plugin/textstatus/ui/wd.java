package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes3.dex */
public final class wd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164426d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164426d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f164426d.getIntent().getLongExtra("KEY_RED_DOT_TYPE", 0L));
    }
}
