package j21;

import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import ph5.n0;

/* loaded from: classes8.dex */
public final class a implements Callable {

    /* renamed from: d */
    public static final a f276178d = new a();

    @Override // java.util.concurrent.Callable
    public Object call() {
        LinkedHashMap linkedHashMap = f.f276190c;
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        Set setKeySet = linkedHashMap.keySet();
        kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
        c cVar = (c) n0.f0(setKeySet);
        com.tencent.mm.sdk.platformtools.g gVar = new com.tencent.mm.sdk.platformtools.g();
        gVar.f182087a = cVar.f276180d;
        gVar.f182088b = cVar.f276181e;
        return gVar;
    }
}
