package rr1;

import android.view.View;

/* loaded from: classes14.dex */
public final /* synthetic */ class e$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f348712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f348713e;

    public /* synthetic */ e$$b(e eVar, View view) {
        this.f348712d = eVar;
        this.f348713e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bs1.a aVar = this.f348712d.f348703d;
        View view = this.f348713e;
        if (aVar.contains(view)) {
            return;
        }
        aVar.add(view);
    }
}
