package com.tencent.mm.feature.finder.live;

import wq4.m11;

/* loaded from: classes.dex */
public final class b3 implements pp2.o4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.r f62768a;

    public b3(di5.r rVar) {
        this.f62768a = rVar;
    }

    @Override // pp2.o4
    public void a(int i16, int i17, String str, m11 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        di5.r rVar = this.f62768a;
        if (rVar != null) {
            rVar.E(Integer.valueOf(i16), Integer.valueOf(i17), str, resp);
        }
    }
}
