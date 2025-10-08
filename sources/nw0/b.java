package nw0;

import com.tencent.mm.ipcinvoker.wx_extension.h0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements ww0.a {

    /* renamed from: a */
    public static final b f314845a = new b();

    /* renamed from: b */
    public static final WeakHashMap f314846b = new WeakHashMap();

    @Override // ww0.a
    public int a(ww0.d rr5, ww0.b bVar, ww0.e scene) {
        o.g(rr5, "rr");
        o.g(scene, "scene");
        l lVar = new l();
        ww0.c cVar = (ww0.c) rr5;
        lVar.f66574a = cVar.f417742b;
        lVar.f66575b = cVar.f417743c;
        lVar.f66576c = cVar.f417745e;
        lVar.f66577d = cVar.f417744d;
        n1 n1VarB = h0.b(lVar.a(), null, new a(rr5, bVar, scene), null);
        if (n1VarB == null) {
            return 0;
        }
        WeakHashMap weakHashMap = f314846b;
        synchronized (weakHashMap) {
        }
        return 0;
    }
}
