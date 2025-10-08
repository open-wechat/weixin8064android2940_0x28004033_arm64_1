package ri;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes11.dex */
public class c0 implements si.c {
    public c0(d0 d0Var) {
    }

    @Override // si.c
    public int a() {
        return 60;
    }

    @Override // si.c
    public boolean b(long j16, int i16) {
        return j16 < ((long) (i16 * 5));
    }

    @Override // si.c
    public void c(List list, int i16) {
        vi.j.f("Matrix.StartupTracer", "[fallback] size:%s targetSize:%s stack:%s", Integer.valueOf(i16), 30, list);
        ListIterator listIterator = list.listIterator(Math.min(i16, 30));
        while (listIterator.hasNext()) {
            listIterator.next();
            listIterator.remove();
        }
    }
}
