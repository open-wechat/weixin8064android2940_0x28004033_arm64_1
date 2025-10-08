package tc;

import java.util.HashSet;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f363411d;

    public c(f fVar) {
        this.f363411d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f363411d;
        rc.c.c("MicroMsg.AppBrandUIdRootFrameLayout", "callOnPanelChanged, size %d", Integer.valueOf(((HashSet) fVar.f363423p).size()));
        if (((HashSet) fVar.f363423p).size() <= 0) {
            return;
        }
        int size = ((HashSet) fVar.f363423p).size();
        d[] dVarArr = new d[size];
        ((HashSet) fVar.f363423p).toArray(dVarArr);
        if (size <= 0) {
            return;
        }
        d dVar = dVarArr[0];
        throw null;
    }
}
