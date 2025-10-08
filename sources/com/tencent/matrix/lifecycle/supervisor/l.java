package com.tencent.matrix.lifecycle.supervisor;

import java.util.Map;

/* loaded from: classes11.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f34266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f34267f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, String str2, int i16) {
        super(1);
        this.f34265d = str;
        this.f34266e = str2;
        this.f34267f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ((g) it.getValue()).o2(this.f34265d, this.f34266e, this.f34267f);
        return oh5.f0.f319900a;
    }
}
