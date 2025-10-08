package vu2;

import com.tencent.mm.plugin.downloader_app.model.q0;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public class e extends CopyOnWriteArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final Object f386198d = new Object();

    public int d(Object obj) {
        int i16 = 0;
        for (int i17 = 0; i17 < size(); i17++) {
            if (Integer.valueOf(((q0) ((d) get(i17))).f91942c).equals(obj)) {
                i16++;
            }
        }
        return i16;
    }

    public int e(d dVar) {
        int size;
        synchronized (this.f386198d) {
            boolean z16 = false;
            size = 0;
            while (true) {
                if (size >= size()) {
                    size = 0;
                    break;
                }
                if (Integer.compare(((q0) dVar).f91942c, Integer.valueOf(((q0) ((d) get(size))).f91942c).intValue()) < 0) {
                    z16 = true;
                    break;
                }
                size++;
            }
            if (!z16) {
                size = size();
            }
            add(size, dVar);
        }
        return size;
    }
}
