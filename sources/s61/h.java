package s61;

import s65.a1;

/* loaded from: classes6.dex */
public final class h implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f352151d;

    public h(k kVar) {
        this.f352151d = kVar;
    }

    @Override // r11.f
    public final void a(String str, r11.b bVar) {
        if ((bVar == null ? -1 : g.f352150a[bVar.ordinal()]) == 1) {
            k kVar = this.f352151d;
            kVar.getClass();
            a1.f(new d(kVar));
        }
    }
}
