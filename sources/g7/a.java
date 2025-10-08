package g7;

import e7.e;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes15.dex */
public class a implements e7.c {

    /* renamed from: a, reason: collision with root package name */
    public b f236435a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f236436b;

    @Override // e7.c
    public int getDuration() {
        int i16;
        try {
            c cVar = (c) this.f236436b.get(r1.size() - 1);
            Iterator it = cVar.f236438b.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                e eVar = (e) it.next();
                if (eVar.f219476a.f219468a.equals("continuous")) {
                    e7.b bVar = eVar.f219476a;
                    i16 = bVar.f219469b + bVar.f219470c;
                } else {
                    i16 = eVar.f219476a.f219469b + 22;
                }
                if (i16 > i17) {
                    i17 = i16;
                }
            }
            return i17 + cVar.f236437a;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // e7.c
    public int getVersion() {
        this.f236435a.getClass();
        return 2;
    }
}
