package com.tencent.luggage.sdk.processes;

import java.util.ArrayList;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f29164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ArrayList arrayList) {
        super(1);
        this.f29164d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s it = (s) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f29164d.add(it);
        return f0.f319900a;
    }
}
