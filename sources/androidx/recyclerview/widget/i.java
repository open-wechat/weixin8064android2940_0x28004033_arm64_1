package androidx.recyclerview.widget;

import java.util.List;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f7767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f7768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7769f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f7770g;

    public i(k kVar, List list, List list2, int i16) {
        this.f7770g = kVar;
        this.f7767d = list;
        this.f7768e = list2;
        this.f7769f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0VarA = h0.a(new g(this), true);
        ((j) this.f7770g.f7802c).execute(new h(this, c0VarA));
    }
}
