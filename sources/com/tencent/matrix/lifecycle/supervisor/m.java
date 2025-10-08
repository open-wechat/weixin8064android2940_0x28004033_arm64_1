package com.tencent.matrix.lifecycle.supervisor;

import java.util.Map;

/* loaded from: classes11.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f34270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f34271f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, String str2, boolean z16) {
        super(1);
        this.f34269d = str;
        this.f34270e = str2;
        this.f34271f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String strA = v.a(v.f34296f);
        StringBuilder sb6 = new StringBuilder("safe dispatchState -> ");
        sb6.append(((ProcessToken) it.getKey()).f34205e);
        sb6.append('-');
        sb6.append(((ProcessToken) it.getKey()).f34206f);
        sb6.append(": ");
        String str = this.f34269d;
        sb6.append(str);
        sb6.append(", ");
        String str2 = this.f34270e;
        sb6.append(str2);
        sb6.append(", ");
        boolean z16 = this.f34271f;
        sb6.append(z16);
        vi.j.c(strA, sb6.toString(), new Object[0]);
        ((g) it.getValue()).y4(str, str2, z16);
        return oh5.f0.f319900a;
    }
}
