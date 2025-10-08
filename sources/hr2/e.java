package hr2;

import bv4.w;
import ho4.i0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import ir2.g;
import java.util.List;
import ph5.c0;

@cv4.b
/* loaded from: classes9.dex */
public final class e extends w implements g {
    public FlutterPlugin aa(Object obj) {
        lr2.b bVar = new lr2.b();
        if (obj instanceof x64.c) {
            x64.c cVar = (x64.c) obj;
            bVar.f299337i = cVar.f421140a;
            Object obj2 = cVar.f421141b;
            bVar.f299338m = obj2 instanceof i0 ? (i0) obj2 : null;
        }
        return bVar;
    }

    public List da() {
        return c0.k(new lr2.b());
    }
}
