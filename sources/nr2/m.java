package nr2;

import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes14.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313470d;

    public m(v vVar) {
        this.f313470d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e4 e4Var;
        v vVar = this.f313470d;
        vVar.f313522n = new e4(new l(vVar), true);
        e4 e4Var2 = vVar.f313522n;
        kotlin.jvm.internal.o.d(e4Var2);
        boolean zE = e4Var2.e();
        if (vVar.f313519k && zE && (e4Var = vVar.f313522n) != null) {
            e4Var.c(500L, 500L);
        }
    }
}
