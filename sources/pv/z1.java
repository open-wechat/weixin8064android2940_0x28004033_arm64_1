package pv;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f331042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f331043e;

    public z1(di5.l lVar, List list) {
        this.f331042d = lVar;
        this.f331043e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        List list = this.f331043e;
        int iC = ph5.b1.c(ph5.d0.q(list, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Object obj : list) {
            linkedHashMap.put(obj, cv.b3.f206188a.a((String) obj, true));
        }
        this.f331042d.invoke(Result.m310boximpl(Result.m311constructorimpl(ph5.c1.r(linkedHashMap))));
    }
}
