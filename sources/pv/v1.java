package pv;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f331013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f331014e;

    public v1(di5.l lVar, List list) {
        this.f331013d = lVar;
        this.f331014e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        List list = this.f331014e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(cv.w0.f206343a.f((String) it.next()));
        }
        this.f331013d.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }
}
