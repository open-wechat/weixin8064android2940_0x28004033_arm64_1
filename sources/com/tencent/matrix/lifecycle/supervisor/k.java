package com.tencent.matrix.lifecycle.supervisor;

import java.util.Map;

/* loaded from: classes11.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f34261e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f34262f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f34263g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, String str2, int i16, boolean z16) {
        super(1);
        this.f34260d = str;
        this.f34261e = str2;
        this.f34262f = i16;
        this.f34263g = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ((g) it.getValue()).Y7(this.f34260d, this.f34261e, this.f34262f, this.f34263g);
        return oh5.f0.f319900a;
    }
}
