package oe2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public abstract class d extends com.tencent.mm.loader.cache.memory.e {

    /* renamed from: b */
    public static final on0.a f318909b;

    /* renamed from: a */
    public final mn0.h f318910a;

    static {
        on0.a aVar = new on0.a();
        aVar.f321071b = "FinderBitmapMemoryGlobalCache";
        aVar.f321070a = Math.max(41943040, aVar.f321070a * 2);
        nn0.g gVarB = nn0.g.b();
        nn0.e eVar = new nn0.e(aVar);
        gVarB.f312824b.put(aVar.f321071b, eVar);
        if (aVar.equals(nn0.g.f312822d)) {
            gVarB.f312823a = eVar;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DefaultBitmapMemoryCache", "cacheConfigure maxSize=" + x8.e0(aVar.f321070a), null);
        f318909b = aVar;
    }

    public d(int i16) {
        this.f318910a = new mn0.h(i16, c.f318901a, f318909b, getClass());
        rh.i.f345935c.c(new b(i16, this));
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void c(sj0.a key, nj0.a aVar, Object obj) {
        Bitmap value = (Bitmap) obj;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        this.f318910a.put(b(key, aVar), value);
    }

    @Override // com.tencent.mm.loader.cache.memory.e
    public void d(sj0.a key, nj0.a aVar) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f318910a.remove(b(key, aVar));
    }
}
