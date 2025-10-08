package uv0;

import android.os.Looper;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m6;

/* loaded from: classes8.dex */
public class i extends k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f376220d;

    public i(o oVar) {
        this.f376220d = oVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        o oVar = this.f376220d;
        oVar.getClass();
        Looper.myQueue().addIdleHandler(new j(oVar));
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m6 m6Var = this.f376220d.f376227a;
        synchronized (m6Var.f182345f) {
            m6Var.f182341b = true;
        }
    }
}
