package vp1;

import com.tencent.mm.plugin.component.editor.t1;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f385310d;

    public c(d dVar) {
        this.f385310d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f385310d) {
            if (this.f385310d.f385312a == null) {
                return;
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator it = this.f385310d.f385312a.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                qp1.a aVar = (qp1.a) it.next();
                if (aVar.b() != 1) {
                    i16++;
                } else {
                    sb6.append(((qp1.l) aVar).f338724s);
                }
            }
            this.f385310d.f385316e = t1.d(sb6.toString());
            this.f385310d.f385317f = i16;
        }
    }
}
