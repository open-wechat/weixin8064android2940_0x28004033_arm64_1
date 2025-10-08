package gu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f256077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f256078e;

    public x2(di5.l lVar, List list) {
        this.f256077d = lVar;
        this.f256078e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Result.Companion companion = Result.INSTANCE;
        List list = this.f256078e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(r.f256012a.b((String) it.next()));
        }
        this.f256077d.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }
}
