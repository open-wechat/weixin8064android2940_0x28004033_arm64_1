package com.tencent.luggage.sdk.processes;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f29162d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar) {
        super(0);
        this.f29162d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new CopyOnWriteArrayList(this.f29162d.o());
    }
}
