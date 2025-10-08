package xc4;

import com.tencent.mm.modelsimple.k0;

/* loaded from: classes4.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f422422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f422423e;

    public k(l lVar, int i16) {
        this.f422423e = lVar;
        this.f422422d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new k0(this.f422422d).doScene(this.f422423e.dispatcher(), new j(this));
    }
}
