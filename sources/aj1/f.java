package aj1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f3879d;

    public f(g gVar) {
        this.f3879d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f3879d;
        if (gVar.f3880a.f3917j.isEmpty()) {
            return;
        }
        Iterator it = gVar.f3880a.f3917j.iterator();
        while (it.hasNext()) {
            Long l16 = (Long) it.next();
            m2.e("MicroMsg.exdevice.BluetoothLEManager", "Cannot scan out Remote device(Mac = %d), Connect Failed!!!", l16);
            h hVar = gVar.f3880a.f3908a;
            if (hVar != null) {
                hVar.a(l16.longValue(), false);
            }
        }
        gVar.f3880a.f3917j.clear();
    }
}
