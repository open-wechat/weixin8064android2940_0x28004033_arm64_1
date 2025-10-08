package ed4;

import com.tencent.mm.modelbase.u0;

/* loaded from: classes10.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f220539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f220540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f220541f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f220542g;

    public d0(e0 e0Var, int i16, int i17, String str) {
        this.f220542g = e0Var;
        this.f220539d = i16;
        this.f220540e = i17;
        this.f220541f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f220542g;
        u0 u0Var = e0Var.f220546e;
        if (u0Var != null) {
            u0Var.onSceneEnd(this.f220539d, this.f220540e, this.f220541f, e0Var);
        }
    }
}
