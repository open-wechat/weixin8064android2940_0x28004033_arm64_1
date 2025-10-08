package go3;

import com.tencent.mm.sdk.platformtools.x3;
import java.util.TimerTask;

/* loaded from: classes9.dex */
public final class h2 extends TimerTask {

    /* renamed from: d */
    public boolean f254916d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.scanner.view.r f254917e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.scanner.view.s f254918f;

    /* renamed from: g */
    public final f2 f254919g;

    public h2(com.tencent.mm.plugin.scanner.view.s sVar, f2 f2Var, com.tencent.mm.plugin.scanner.view.r rVar) {
        this.f254918f = sVar;
        this.f254919g = f2Var;
        this.f254917e = rVar;
    }

    @Override // java.util.TimerTask
    public boolean cancel() {
        boolean zCancel = super.cancel();
        this.f254916d = true;
        f2 f2Var = this.f254919g;
        if (f2Var != null) {
            f2Var.onDismiss();
        }
        return zCancel;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        x3.h(new g2(this));
    }
}
