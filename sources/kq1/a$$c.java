package kq1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final /* synthetic */ class a$$c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f293583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qq1.a f293584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f293585f;

    public /* synthetic */ a$$c(a aVar, qq1.a aVar2, int i16) {
        this.f293583d = aVar;
        this.f293584e = aVar2;
        this.f293585f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f293583d;
        aVar.getClass();
        int i16 = this.f293584e.f338900d;
        zq1.f fVar = aVar.f293567m;
        List listF = fVar.f();
        Map map = fVar.f446990n;
        if (this.f293585f == 1) {
            ArrayList arrayList = (ArrayList) listF;
            if (arrayList.size() - 2 >= 0) {
                ((HashMap) map).put(Integer.valueOf(i16), (String) arrayList.get(arrayList.size() - 2));
            }
        } else {
            ArrayList arrayList2 = (ArrayList) listF;
            if (arrayList2.size() - 1 >= 0) {
                ((HashMap) map).put(Integer.valueOf(i16), (String) arrayList2.get(arrayList2.size() - 1));
            }
        }
        Map map2 = fVar.f446989m;
        ((HashMap) map2).put(Integer.valueOf(i16), i16 + "-" + System.currentTimeMillis());
    }
}
