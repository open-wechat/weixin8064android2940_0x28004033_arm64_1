package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes3.dex */
public final class zd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164496d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f164496d.getIntent().getIntExtra("key_source", 0));
    }
}
