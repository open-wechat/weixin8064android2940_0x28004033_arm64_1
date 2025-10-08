package mc5;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a */
    public static nc5.a f303875a;

    public static void a(Context context, b bVar) {
        if (f303875a == null) {
            f303875a = new nc5.a(context);
        }
        nc5.a aVar = f303875a;
        aVar.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            if (arrayList.size() == 0) {
                if (bVar != null) {
                    ((gh0.b) bVar).a(-10, null);
                    return;
                }
                return;
            }
            pc5.a aVar2 = new pc5.a();
            aVar2.f326569f = aVar.b();
            pc5.c cVar = new pc5.c();
            aVar2.f326567d = cVar;
            cVar.f326592d = 6;
            cVar.f326593e = 1;
            cVar.f326594f = 0;
            cVar.f326595g = 0;
            cVar.f326596h = 0;
            cVar.f326597i = null;
            cVar.f326598m = 0;
            cVar.f326603r = 1;
            aVar2.f326568e = new ArrayList();
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                nc5.a.a(aVar.f310009a, (a) arrayList.get(i16), i16);
                aVar2.f326568e.add(null);
            }
            byte[] bArrA = aVar.f310010b.a(aVar2);
            if (bArrA == null) {
                if (bVar != null) {
                    ((gh0.b) bVar).a(-20, null);
                }
            } else if (bVar != null) {
                ((gh0.b) bVar).a(0, bArrA);
            }
        } catch (Throwable unused) {
            if (bVar != null) {
                ((gh0.b) bVar).a(-100, null);
            }
        }
    }
}
