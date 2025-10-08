package to;

import android.graphics.Canvas;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes14.dex */
public abstract class a {

    /* renamed from: a */
    public int f366046a;

    /* renamed from: b */
    public final TreeSet f366047b;

    /* renamed from: c */
    public final List f366048c = new LinkedList();

    /* renamed from: d */
    public final wo.b f366049d;

    /* renamed from: e */
    public vo.d f366050e;

    /* renamed from: f */
    public final b f366051f;

    /* renamed from: g */
    public final xo.i f366052g;

    /* renamed from: h */
    public final xo.e f366053h;

    public a(vo.d dVar, b bVar, Comparator comparator, xo.i iVar, xo.e eVar) {
        this.f366050e = dVar;
        this.f366051f = bVar;
        this.f366052g = iVar;
        this.f366053h = eVar;
        this.f366049d = new wo.b(bVar);
        this.f366047b = new TreeSet(comparator);
        e();
    }

    public abstract void a();

    public final void b(Canvas canvas, long j16, View view) {
        xo.e eVar;
        x xVar = (x) this;
        List list = xVar.f366115o;
        if (list != null) {
            ((LinkedList) list).clear();
        }
        int size = ((ArrayList) xVar.f366114n).size();
        for (int i16 = 0; i16 < size; i16++) {
            ((List) ((ArrayList) xVar.f366114n).get(i16)).size();
            Iterator it = ((List) ((ArrayList) xVar.f366114n).get(i16)).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                eVar = xVar.f366053h;
                if (!zHasNext) {
                    break;
                }
                uo.a aVar = (uo.a) it.next();
                if (aVar.f374540r) {
                    if (xVar.f366115o == null) {
                        xVar.f366115o = new LinkedList();
                    }
                    ((LinkedList) xVar.f366115o).add(aVar);
                } else {
                    aVar.h(eVar.f425670b, eVar.f425669a);
                    long j17 = eVar.f425669a;
                    long j18 = aVar.f374526d;
                    if (!(j18 > 0 && j17 - j18 < 0)) {
                        xVar.c(canvas, aVar, view);
                    }
                }
            }
            List list2 = xVar.f366115o;
            if (list2 != null && !list2.isEmpty()) {
                for (uo.a aVar2 : xVar.f366115o) {
                    aVar2.h(eVar.f425670b, eVar.f425669a);
                    long j19 = eVar.f425669a;
                    long j26 = aVar2.f374526d;
                    if (!(j26 > 0 && j19 - j26 < 0)) {
                        xVar.c(canvas, aVar2, view);
                    }
                }
                ((LinkedList) xVar.f366115o).clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.graphics.Canvas r17, uo.a r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: to.a.c(android.graphics.Canvas, uo.a, android.view.View):void");
    }

    public abstract uo.a d(xo.m mVar);

    public abstract void e();

    public void f(boolean z16) {
        wo.b bVar = this.f366049d;
        if (bVar.f394053a != z16) {
            m2.j("DanmakuDrawer", String.format("set AsyncDrawContextValid:%b", Boolean.valueOf(z16)), null);
        }
        bVar.f394053a = z16;
    }
}
