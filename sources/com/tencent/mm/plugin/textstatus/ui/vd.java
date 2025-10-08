package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes10.dex */
public final class vd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        super(0);
        this.f164401d = textStatusOtherTopicFriendsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity = this.f164401d;
            MvvmList mvvmList = textStatusOtherTopicFriendsActivity.f163731s;
            if (mvvmList != null) {
                MvvmList.v(mvvmList, x54.n.f420897i.a(textStatusOtherTopicFriendsActivity), false, 2, null);
            }
        } catch (Throwable unused) {
        }
        return oh5.f0.f319900a;
    }
}
