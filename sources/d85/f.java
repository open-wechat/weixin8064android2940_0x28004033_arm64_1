package d85;

import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f209089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar) {
        super(0);
        this.f209089d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        n85.c.f309425a.i("MicroMsg.MVR.RenderComponentManager", "triger io ", new Object[0]);
        k kVar = this.f209089d;
        e85.e eVar = new e85.e(0, "gl_io", 1, null);
        k kVar2 = this.f209089d;
        kotlinx.coroutines.l.d(kVar2.f209097f, null, null, new e(eVar, kVar2, null), 3, null);
        k.b(kVar, eVar, null, 0, 3, null);
        return eVar;
    }
}
