package we2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.megavideo.topstory.flow.h f391462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f391463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(com.tencent.mm.plugin.finder.megavideo.topstory.flow.h hVar, a1 a1Var) {
        super(1);
        this.f391462d = hVar;
        this.f391463e = a1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        WeakReference it = (WeakReference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object obj2 = it.get();
        boolean z17 = true;
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.h hVar = this.f391462d;
        boolean z18 = obj2 == hVar;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            this.f391463e.getClass();
            m2.j("Finder.TopStoryMegaVideoPreload", "remove preload listener=" + hVar, null);
        }
        return Boolean.valueOf(z18);
    }
}
