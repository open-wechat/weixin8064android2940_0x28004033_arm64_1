package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Context;
import wq4.ri6;
import wq4.vi5;

@cv4.b
/* loaded from: classes8.dex */
public final class w extends bv4.w implements q {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.q
    public p W1(Context context, ri6 userAvatarInfo, vi5 scopeInfo, n eventListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userAvatarInfo, "userAvatarInfo");
        kotlin.jvm.internal.o.g(scopeInfo, "scopeInfo");
        kotlin.jvm.internal.o.g(eventListener, "eventListener");
        MMUserAvatarInfo mMUserAvatarInfo = new MMUserAvatarInfo(userAvatarInfo);
        String Scope = scopeInfo.f412557d;
        kotlin.jvm.internal.o.f(Scope, "Scope");
        return new m0(context, mMUserAvatarInfo, Scope, eventListener);
    }
}
