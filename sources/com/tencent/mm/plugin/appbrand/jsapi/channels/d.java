package com.tencent.mm.plugin.appbrand.jsapi.channels;

import pp2.m4;

/* loaded from: classes8.dex */
public final class d implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f75703a;

    public d(e eVar) {
        this.f75703a = eVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        b bVar = EnterFinderResult.CREATOR;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        bVar.getClass();
        this.f75703a.finishProcess(new EnterFinderResult(iIntValue, null));
    }
}
