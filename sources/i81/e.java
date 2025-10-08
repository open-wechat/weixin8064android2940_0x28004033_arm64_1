package i81;

import com.tencent.mm.plugin.appbrand.jsapi.t;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f268265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f268266e;

    public e(a aVar, t tVar) {
        this.f268266e = aVar;
        this.f268265d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.r(this.f268266e, this.f268265d);
    }
}
