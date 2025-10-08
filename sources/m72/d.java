package m72;

import android.graphics.Rect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.o;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f303009d;

    /* renamed from: e */
    public final /* synthetic */ l92.b f303010e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, l92.b bVar) {
        super(0);
        this.f303009d = fVar;
        this.f303010e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        Map map;
        f fVar = this.f303009d;
        ((LinkedHashMap) fVar.f303018o).clear();
        Map map2 = fVar.f303018o;
        map2.putAll(this.f303010e.f296808a);
        Map map3 = fVar.f303016m;
        Iterator it = ((LinkedHashMap) map3).entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map = fVar.f303017n;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            o oVar = (o) ((LinkedHashMap) map).get(entry.getKey());
            if (!map2.containsKey(entry.getKey()) || oVar == null) {
                fVar.Q3((a) entry.getValue());
                it.remove();
            } else {
                ((a) entry.getValue()).f303002c = (Rect) ((LinkedHashMap) map2).get(entry.getKey());
                f.N3(fVar, (a) entry.getValue(), ((Number) oVar.f319916e).intValue());
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
            if (!map3.containsKey(entry2.getKey())) {
                fVar.S3((String) entry2.getKey(), (String) ((o) entry2.getValue()).f319915d, ((Number) ((o) entry2.getValue()).f319916e).intValue());
            }
        }
        return f0.f319900a;
    }
}
