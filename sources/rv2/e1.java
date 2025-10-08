package rv2;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f349804d;

    /* renamed from: e */
    public final /* synthetic */ i1 f349805e;

    public e1(i1 i1Var, ArrayList arrayList) {
        this.f349805e = i1Var;
        this.f349804d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        i1 i1Var = this.f349805e;
        i1Var.f349835d.clear();
        ArrayList arrayList = this.f349804d;
        if (arrayList != null) {
            i1Var.f349835d.addAll(arrayList);
        }
        i1Var.notifyDataSetChanged();
    }
}
