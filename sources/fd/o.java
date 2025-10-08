package fd;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f227844d;

    public o(t tVar) {
        this.f227844d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (String str : this.f227844d.f227854e) {
            e eVar = this.f227844d.f227852c;
            if (eVar.f227831g) {
                eVar.b(str);
            } else {
                if (eVar.f227830f == null) {
                    eVar.f227830f = new LinkedList();
                }
                eVar.f227830f.add(str);
            }
        }
        ((LinkedList) this.f227844d.f227854e).clear();
    }
}
