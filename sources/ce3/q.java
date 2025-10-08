package ce3;

import java.util.LinkedList;
import wq4.tt4;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f23261d;

    public q(r rVar) {
        this.f23261d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f23261d;
        if (rVar.da() != null) {
            LinkedList linkedList = new LinkedList();
            rVar.requireAccountInitialized();
            for (int i16 = 0; i16 < 100 && i16 < rVar.f23264f.size(); i16++) {
                linkedList.add((tt4) rVar.f23264f.get(i16));
            }
            rVar.f23263e.c(linkedList);
        }
    }
}
