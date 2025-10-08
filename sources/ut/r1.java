package ut;

import com.tencent.mm.sdk.event.IEvent;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class r1 extends com.tencent.mm.sdk.event.n {
    public r1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!zf1.f.f444533j) {
            synchronized (zf1.a.class) {
                Iterator it = zf1.a.f444529a.iterator();
                while (it.hasNext()) {
                    ((zf1.a) it.next()).b();
                }
                zf1.a.f444529a.clear();
            }
            zf1.f.f444531h = "key".getBytes();
            zf1.f.f444530g = 0;
            zf1.f.f444532i = null;
            zf1.f.f444533j = false;
        }
        return false;
    }
}
