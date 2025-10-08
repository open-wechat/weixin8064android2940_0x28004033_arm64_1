package ho0;

import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import zj0.s0;

/* loaded from: classes12.dex */
public final class s {

    /* renamed from: a */
    public final s0 f263590a;

    /* renamed from: b */
    public final jo0.a f263591b;

    /* renamed from: c */
    public final r f263592c;

    /* renamed from: d */
    public final oh5.g f263593d;

    /* renamed from: e */
    public final oh5.g f263594e;

    /* renamed from: f */
    public final ConcurrentHashMap f263595f;

    /* renamed from: g */
    public final ConcurrentHashMap f263596g;

    /* renamed from: h */
    public final ConcurrentHashMap f263597h;

    /* renamed from: i */
    public final x0 f263598i;

    /* renamed from: j */
    public final ConcurrentHashMap f263599j;

    public s(s0 s0Var, jo0.a requestListener) {
        kotlin.jvm.internal.o.g(requestListener, "requestListener");
        this.f263590a = s0Var;
        this.f263591b = requestListener;
        this.f263592c = new r(this);
        this.f263593d = oh5.h.a(new n(this));
        this.f263594e = oh5.h.a(new o(this));
        this.f263595f = new ConcurrentHashMap();
        this.f263596g = new ConcurrentHashMap();
        this.f263597h = new ConcurrentHashMap();
        this.f263598i = y0.a(p1.f293214a.plus(r3.a(null, 1, null)));
        this.f263599j = new ConcurrentHashMap();
    }

    public final void a() {
        ConcurrentHashMap concurrentHashMap = this.f263597h;
        for (q2 q2Var : concurrentHashMap.values()) {
            kotlin.jvm.internal.o.d(q2Var);
            o2.a(q2Var, null, 1, null);
        }
        concurrentHashMap.clear();
        eo0.j jVar = (eo0.j) ((oh5.n) this.f263593d).getValue();
        if (jVar != null) {
            jVar.cancel();
        }
        this.f263595f.clear();
        this.f263596g.clear();
    }

    public final String b(String str, String str2, String str3) {
        byte[] bytes = (str3 + '_' + str + '_' + str2).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        kotlin.jvm.internal.o.f(strG, "getMessageDigest(...)");
        return strG;
    }

    public final String c(List list) {
        while (true) {
            String string = "";
            for (Object obj : list) {
                if (obj instanceof l) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(string);
                    l lVar = (l) obj;
                    sb6.append(lVar.f263556b.getText());
                    MJTimeRange timeRange = lVar.f263556b.getTimeRange();
                    kotlin.jvm.internal.o.f(timeRange, "getTimeRange(...)");
                    sb6.append(oq0.o.c(timeRange));
                    string = sb6.toString();
                } else if (obj instanceof CaptionItem) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(string);
                    CaptionItem captionItem = (CaptionItem) obj;
                    sb7.append(captionItem.getText());
                    MJTimeRange timeRange2 = captionItem.getTimeRange();
                    kotlin.jvm.internal.o.f(timeRange2, "getTimeRange(...)");
                    sb7.append(oq0.o.c(timeRange2));
                    string = sb7.toString();
                }
            }
            return string;
        }
    }

    public final void d(do0.d dVar) {
        ConcurrentHashMap concurrentHashMap = this.f263597h;
        q2 q2Var = (q2) concurrentHashMap.get(dVar);
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        concurrentHashMap.remove(dVar);
        this.f263595f.remove(dVar);
        this.f263596g.remove(dVar);
    }
}
