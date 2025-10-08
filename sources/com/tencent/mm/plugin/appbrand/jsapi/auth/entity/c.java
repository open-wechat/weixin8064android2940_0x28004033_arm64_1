package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.content.Context;
import wq4.ri6;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class c implements q {

    /* renamed from: d, reason: collision with root package name */
    public static final c f75022d = new c();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.entity.q
    public p W1(Context context, ri6 userAvatarInfo, vi5 scopeInfo, n eventListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userAvatarInfo, "userAvatarInfo");
        kotlin.jvm.internal.o.g(scopeInfo, "scopeInfo");
        kotlin.jvm.internal.o.g(eventListener, "eventListener");
        return new b(userAvatarInfo, scopeInfo, eventListener);
    }
}
