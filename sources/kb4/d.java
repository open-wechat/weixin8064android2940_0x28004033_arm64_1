package kb4;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import l65.j;
import l65.w;

/* loaded from: classes13.dex */
public final class d implements q65.f {

    /* renamed from: a, reason: collision with root package name */
    public String f288267a = "";

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f288268b;

    public d(w wVar) {
        this.f288268b = wVar;
    }

    @Override // q65.f
    public void a(long j16) {
        Object next;
        String str;
        g gVar = g.f288272a;
        a aVar = g.f288276e;
        if ((aVar != null ? aVar.f288262a : null) != null) {
            Iterator it = this.f288268b.f296265l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                j jVar = (j) next;
                if (jVar.f296189d <= j16 && jVar.f296190e > j16) {
                    break;
                }
            }
            j jVar2 = (j) next;
            if (o.b(jVar2 != null ? jVar2.f296186a : null, this.f288267a)) {
                return;
            }
            g gVar2 = g.f288272a;
            int iA = gVar2.a(jVar2 != null ? jVar2.f296186a : null);
            if (((ArrayList) g.f288280i).contains(Integer.valueOf(iA))) {
                gVar2.h(iA);
            }
            if (jVar2 == null || (str = jVar2.f296186a) == null) {
                str = "";
            }
            this.f288267a = str;
        }
    }

    @Override // q65.f
    public void b() {
    }
}
