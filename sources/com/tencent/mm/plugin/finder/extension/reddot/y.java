package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.kr2;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f100222d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kr2 it = (kr2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.f403377i, "finder_wx_private_msg_entrance") || kotlin.jvm.internal.o.b(it.f403377i, "WxMessageEntry") || kotlin.jvm.internal.o.b(it.f403377i, "TLPersonalCenter") || kotlin.jvm.internal.o.b(it.f403377i, "FinderMentionEntrance") || kotlin.jvm.internal.o.b(it.f403377i, "Discovery"));
    }
}
