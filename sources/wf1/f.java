package wf1;

import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes8.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f391551e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p pVar, w wVar) {
        super(0);
        this.f391550d = pVar;
        this.f391551e = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        ((LinkedList) ((oh5.n) this.f391550d.f391581h).getValue()).addFirst(new zs4.c(this.f391551e));
        return f0.f319900a;
    }
}
