package s41;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f351735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f351736e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f351737f;

    public c(l lVar, int i16, j0 j0Var) {
        this.f351735d = lVar;
        this.f351736e = i16;
        this.f351737f = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f351735d.a(this.f351736e, this.f351737f.o("ok"));
    }
}
