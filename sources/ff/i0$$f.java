package ff;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final /* synthetic */ class i0$$f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f228530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f228531e;

    public /* synthetic */ i0$$f(i0 i0Var, String str) {
        this.f228530d = i0Var;
        this.f228531e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var = this.f228530d;
        o oVar = i0Var.f228509i;
        if (oVar == null) {
            m2.s(i0Var.x(), "run#operate, adapter is null", null);
        } else {
            oVar.g(this.f228531e, null);
        }
    }
}
