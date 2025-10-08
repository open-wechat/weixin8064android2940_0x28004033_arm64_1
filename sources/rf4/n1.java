package rf4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f345077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f345078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f345079f;

    public n1(int i16, Map map, Object[] objArr) {
        this.f345077d = i16;
        this.f345078e = map;
        this.f345079f = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = p1.f345097b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i0 i0Var = (i0) it.next();
                if (i0Var != null) {
                    i0Var.U5(this.f345077d, this.f345078e, this.f345079f);
                }
            }
        }
    }
}
