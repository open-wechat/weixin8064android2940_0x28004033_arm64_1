package d4;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class j implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f208040a;

    public j(String str) {
        this.f208040a = str;
    }

    @Override // f4.a
    public void accept(Object obj) {
        k kVar = (k) obj;
        synchronized (l.f208045c) {
            t0.n nVar = l.f208046d;
            ArrayList arrayList = (ArrayList) nVar.getOrDefault(this.f208040a, null);
            if (arrayList == null) {
                return;
            }
            nVar.remove(this.f208040a);
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                ((f4.a) arrayList.get(i16)).accept(kVar);
            }
        }
    }
}
