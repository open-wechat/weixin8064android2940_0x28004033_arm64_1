package r75;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f343030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f343031e;

    public f(List list, g gVar) {
        this.f343030d = list;
        this.f343031e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jNanoTime = System.nanoTime();
        c cVar = new c(this.f343031e, "ViewCreate", d.f343021e, jNanoTime, 0, 8, null);
        List list = this.f343030d;
        list.add(cVar);
        StringBuilder sb6 = new StringBuilder();
        ArrayList<oh5.o> arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            c cVar2 = (c) obj;
            if (i16 > 0) {
                arrayList.add(new oh5.o(Integer.valueOf(((c) list.get(i16 - 1)).f343014b), Integer.valueOf(cVar2.f343014b), Float.valueOf((cVar2.f343013a - r5.f343013a) / 1000000.0f)));
            }
            i16 = i17;
        }
        if (arrayList.size() > 1) {
            ph5.g0.t(arrayList, new e());
        }
        for (oh5.o oVar : arrayList) {
            StringBuilder sb7 = new StringBuilder("[");
            sb7.append(((Number) oVar.f319915d).intValue());
            sb7.append('-');
            sb7.append(((Number) oVar.f319916e).intValue());
            sb7.append(": ");
            String str = String.format("%.3fms", Arrays.copyOf(new Object[]{oVar.f319917f}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            sb7.append(str);
            sb7.append("] ");
            sb6.append(sb7.toString());
        }
        c cVar3 = (c) ph5.n0.Y(list, 0);
        long j16 = jNanoTime - (cVar3 != null ? cVar3.f343013a : 0L);
        g gVar = this.f343031e;
        gVar.j();
        int i18 = gVar.f343034a;
        int i19 = gVar.f343035b;
        kotlin.jvm.internal.o.f(String.format("%.3fms", Arrays.copyOf(new Object[]{Float.valueOf(j16 / 1000000.0f)}, 1)), "format(...)");
    }
}
