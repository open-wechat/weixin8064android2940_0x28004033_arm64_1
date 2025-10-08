package lh4;

import oh5.f0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f298225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f298226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f298227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, y yVar, String str2) {
        super(1);
        this.f298225d = str;
        this.f298226e = yVar;
        this.f298227f = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String prefetchId = (String) obj;
        kotlin.jvm.internal.o.g(prefetchId, "prefetchId");
        String str2 = this.f298225d;
        if (str2 == null || n0.K(str2)) {
            str = "";
        } else {
            str = "," + str2;
        }
        jh4.c.v(this.f298226e, this.f298227f, "{target:'" + prefetchId + '\'' + str + '}', null, 4, null);
        return f0.f319900a;
    }
}
