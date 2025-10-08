package com.tencent.mm.feature.avatar;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f62059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(com.tencent.mm.ipcinvoker.r rVar) {
        super(1);
        this.f62059d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String avatarPath = (String) obj;
        kotlin.jvm.internal.o.g(avatarPath, "avatarPath");
        this.f62059d.a(new IPCString(avatarPath));
        return oh5.f0.f319900a;
    }
}
