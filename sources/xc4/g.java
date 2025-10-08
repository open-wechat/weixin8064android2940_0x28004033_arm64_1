package xc4;

import com.tencent.mm.modelsimple.k0;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f422406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f422407e;

    public g(h hVar, int i16) {
        this.f422407e = hVar;
        this.f422406d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new k0(this.f422406d).doScene(this.f422407e.dispatcher(), new f(this));
    }
}
