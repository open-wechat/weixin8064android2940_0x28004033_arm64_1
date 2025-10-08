package s64;

import java.util.HashMap;
import oh5.f0;

/* loaded from: classes14.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f352315d;

    /* renamed from: e */
    public final /* synthetic */ String f352316e;

    /* renamed from: f */
    public final /* synthetic */ x f352317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, String str, x xVar) {
        super(0);
        this.f352315d = rVar;
        this.f352316e = str;
        this.f352317f = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f352315d;
        HashMap map = rVar.f352324b;
        String str = this.f352316e;
        boolean zContainsKey = map.containsKey(str);
        x xVar = this.f352317f;
        if (zContainsKey) {
            dm.c cVar = new dm.c();
            int iC = r.c(rVar, str, cVar);
            if (xVar != null) {
                xVar.a(iC, cVar);
            }
        } else if (xVar != null) {
            xVar.a(-1, null);
        }
        return f0.f319900a;
    }
}
