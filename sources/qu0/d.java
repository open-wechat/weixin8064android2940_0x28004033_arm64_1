package qu0;

import com.tencent.mm.modelsimple.k0;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f340161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f340162e;

    public d(g gVar, int i16) {
        this.f340162e = gVar;
        this.f340161d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        new k0(this.f340161d).doScene(this.f340162e.dispatcher(), new c(this));
    }
}
