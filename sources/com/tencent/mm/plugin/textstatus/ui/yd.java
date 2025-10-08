package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class yd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164471d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f164471d.findViewById(R.id.m91);
    }
}
