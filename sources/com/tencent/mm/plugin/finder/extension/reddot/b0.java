package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;

/* loaded from: classes5.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f99596d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String str) {
        super(1);
        this.f99596d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kr2 it = (kr2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.f403391z, this.f99596d) && (kotlin.jvm.internal.o.b(it.f403377i, "MemberNotificationCenterLike") || kotlin.jvm.internal.o.b(it.f403377i, "MemberNotificationCenterJoin") || kotlin.jvm.internal.o.b(it.f403377i, "MemberNotificationCenterComment") || kotlin.jvm.internal.o.b(it.f403377i, "AuthorProfileMemberNotify")));
    }
}
