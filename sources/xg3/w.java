package xg3;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f423529d;

    public w(x xVar) {
        this.f423529d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = ((ArrayList) this.f423529d.f423537d.f423557c).iterator();
        while (it.hasNext()) {
            ((y) it.next()).a();
        }
    }
}
