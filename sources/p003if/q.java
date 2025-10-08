package p003if;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269716d;

    public q(f fVar) {
        this.f269716d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269716d;
        m2.j(fVar.B(), "*** handler(%s) handleWebViewDestroy", fVar.q());
        fVar.M();
    }
}
