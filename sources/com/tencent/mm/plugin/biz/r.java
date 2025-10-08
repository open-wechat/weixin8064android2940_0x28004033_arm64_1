package com.tencent.mm.plugin.biz;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import oh5.f0;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f88452d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.tencent.mm.ipcinvoker.r rVar) {
        super(1);
        this.f88452d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        this.f88452d.a(new IPCBoolean(bool != null ? bool.booleanValue() : true));
        return f0.f319900a;
    }
}
