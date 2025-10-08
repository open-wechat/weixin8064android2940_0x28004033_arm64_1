package e65;

import android.util.Pair;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pair f219419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f219420e;

    public j(q qVar, Pair pair, Object obj) {
        this.f219419d = pair;
        this.f219420e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((e) this.f219419d.first).a(this.f219420e);
    }
}
