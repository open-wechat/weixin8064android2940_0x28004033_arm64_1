package nx0;

import java.util.ArrayList;
import wq4.ta3;

/* loaded from: classes7.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f315029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f315030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f315031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f315032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f315033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ta3 f315034i;

    public f1(String str, int i16, int i17, String str2, g0 g0Var, ta3 ta3Var) {
        this.f315029d = str;
        this.f315030e = i16;
        this.f315031f = i17;
        this.f315032g = str2;
        this.f315033h = g0Var;
        this.f315034i = ta3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1.f315040f.remove(this.f315029d);
        ArrayList arrayList = (ArrayList) g1.f315041g.remove(this.f315029d);
        ((rd5.t0) rd5.t0.f344539d).B(new e1(arrayList, this.f315030e, this.f315031f, this.f315032g, this.f315033h, this.f315034i));
    }
}
