package androidx.fragment.app;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7046d;

    public k(p pVar, ArrayList arrayList) {
        this.f7046d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        r2.k(this.f7046d, 4);
    }
}
