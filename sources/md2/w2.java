package md2;

import wq4.bg1;

/* loaded from: classes3.dex */
public final class w2 implements rb2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tb2.e f304267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f304268b;

    public w2(tb2.e eVar, di5.a aVar) {
        this.f304267a = eVar;
        this.f304268b = aVar;
    }

    @Override // rb2.d0
    public void a(int i16, int i17, String str, bg1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        if (i16 == 0 && i17 == 0) {
            ((zd2.v0) this.f304267a.a(zd2.v0.class)).N3().m(resp);
            di5.a aVar = this.f304268b;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
