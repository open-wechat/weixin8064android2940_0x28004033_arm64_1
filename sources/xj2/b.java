package xj2;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a */
    public final tb2.e f424099a;

    /* renamed from: b */
    public final ak2.d f424100b;

    /* renamed from: c */
    public final a f424101c;

    public b(tb2.e eVar, int i16, boolean z16, ak2.d dVar, a aVar) {
        this.f424099a = eVar;
        this.f424100b = dVar;
        this.f424101c = aVar;
        dk2.d dVar2 = (dk2.d) a(dk2.d.class);
        if (dVar2 != null) {
            dVar2.f212107s = i16;
            dVar2.f212103o = z16;
            com.tencent.mm.sdk.platformtools.m2.j("LiveMsgOffsetSlice", "init scene:" + i16 + ", enableBulletMsg:" + z16, null);
        }
    }

    public final androidx.lifecycle.c1 a(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        tb2.e eVar = this.f424099a;
        if (eVar != null) {
            return eVar.a(bu5);
        }
        return null;
    }
}
