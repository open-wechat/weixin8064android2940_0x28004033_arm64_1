package xc4;

import com.tencent.mm.modelsimple.k0;

/* loaded from: classes8.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f422429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f422430e;

    public n(o oVar, int i16) {
        this.f422430e = oVar;
        this.f422429d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new k0(this.f422429d).doScene(this.f422430e.dispatcher(), new m(this));
    }
}
