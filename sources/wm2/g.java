package wm2;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar) {
        super(1);
        this.f393599d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String link = (String) obj;
        kotlin.jvm.internal.o.g(link, "link");
        n nVar = this.f393599d;
        nVar.getClass();
        hp2.j.f264186a.a(nVar.f393626d, ph5.c0.i(new hp2.f(1, 0, 0, new l(link, nVar), null, 22, null), new hp2.f(2, R.color.Red_100, 0, new m(nVar), null, 20, null)), null);
        return oh5.f0.f319900a;
    }
}
