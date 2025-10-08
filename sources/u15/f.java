package u15;

import ah0.v;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f368969d;

    /* renamed from: e */
    public final /* synthetic */ Intent f368970e;

    public f(i iVar, Intent intent) {
        this.f368969d = iVar;
        this.f368970e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (i.f368973d.e(true)) {
            v.V(new e(this.f368969d, this.f368970e));
        } else {
            m2.j("MicroMsg.MatrixMemoryHookResultHelper", "skip start ui, no leak now", null);
        }
    }
}
