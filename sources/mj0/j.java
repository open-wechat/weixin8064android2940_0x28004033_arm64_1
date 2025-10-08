package mj0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes15.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f305583d;

    /* renamed from: e */
    public final /* synthetic */ sj0.a f305584e;

    /* renamed from: f */
    public final /* synthetic */ rj0.e f305585f;

    /* renamed from: g */
    public final /* synthetic */ w1 f305586g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, sj0.a aVar, rj0.e eVar, w1 w1Var) {
        super(0);
        this.f305583d = lVar;
        this.f305584e = aVar;
        this.f305585f = eVar;
        this.f305586g = w1Var;
    }

    @Override // di5.a
    public Object invoke() {
        sj0.a aVar;
        l lVar = this.f305583d;
        ConcurrentHashMap concurrentHashMap = lVar.f305591a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = this.f305584e;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (o.b(((oh5.l) entry.getValue()).f319907d, aVar)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            m2.j(l.f305590d, "onDataItemLoadEnd can not found " + aVar, null);
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object obj = this.f305585f.f346457b;
            if (obj != null) {
                m2.j(l.f305590d, "dispatch " + ((oh5.l) entry2.getValue()).f319908e + " resource " + obj + " url " + aVar + "  try get:" + ((f) ((oh5.l) entry2.getValue()).f319908e).f305578a.a() + " makeSureUIThread: " + this.f305586g, null);
                f fVar = (f) ((oh5.l) entry2.getValue()).f319908e;
                i iVar = new i(lVar, entry2, aVar);
                try {
                    fVar.a(obj, iVar);
                } catch (Exception e16) {
                    m2.j(l.f305590d, "exception " + e16.getMessage(), null);
                    iVar.a(true);
                }
            }
        }
        return f0.f319900a;
    }
}
