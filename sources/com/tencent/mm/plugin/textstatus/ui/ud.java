package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes10.dex */
public final class ud extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164384d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity = this.f164384d;
            MvvmList mvvmList = textStatusOtherTopicFriendsActivity.f163731s;
            if (mvvmList != null) {
                MvvmList.v(mvvmList, x54.n.f420897i.a(textStatusOtherTopicFriendsActivity), false, 2, null);
            }
        } catch (Throwable unused) {
        }
        return oh5.f0.f319900a;
    }
}
