package bq4;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f17423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17424e;

    public j(l lVar, ArrayList arrayList) {
        this.f17423d = lVar;
        this.f17424e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f17423d.f17410b;
        if (aVar != null) {
            aVar.a(this.f17424e);
        }
    }
}
