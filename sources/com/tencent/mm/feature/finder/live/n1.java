package com.tencent.mm.feature.finder.live;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f62971d = new n1();

    public n1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCBoolean result = (IPCBoolean) obj;
        kotlin.jvm.internal.o.g(result, "result");
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveExternalService", "[startWxApp] result=" + result, null);
        return oh5.f0.f319900a;
    }
}
