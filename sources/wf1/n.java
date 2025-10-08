package wf1;

import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes8.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f391570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f391571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f391572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f391573g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, String str, String str2, String str3) {
        super(0);
        this.f391570d = pVar;
        this.f391571e = str;
        this.f391572f = str2;
        this.f391573g = str3;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = ((LinkedList) ((oh5.n) this.f391570d.f391581h).getValue()).iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            w wVar = (w) ((zs4.c) it.next()).get();
            if (wVar == null) {
                it.remove();
            } else {
                wVar.b(this.f391571e, this.f391572f, this.f391573g);
            }
        }
        return f0.f319900a;
    }
}
