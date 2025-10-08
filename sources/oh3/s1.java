package oh3;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class s1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f319822d;

    /* renamed from: e */
    public final /* synthetic */ mh3.y f319823e;

    /* renamed from: f */
    public final /* synthetic */ t1 f319824f;

    public s1(t1 t1Var, int i16, mh3.y yVar) {
        this.f319824f = t1Var;
        this.f319822d = i16;
        this.f319823e = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        mh3.y yVar;
        int i16;
        Iterator it = this.f319824f.f319834e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            yVar = this.f319823e;
            i16 = this.f319822d;
            if (!zHasNext) {
                break;
            } else {
                ((mh3.t) it.next()).b1(i16, yVar);
            }
        }
        Iterator it5 = ((zq.c) zq.g.f(mh3.x.class)).all().iterator();
        while (it5.hasNext()) {
            ((mh3.x) ((zq.q) it5.next()).get()).b1(i16, yVar);
        }
    }
}
