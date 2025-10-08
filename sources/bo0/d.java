package bo0;

import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f17164d;

    public d(e eVar) {
        this.f17164d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f17164d;
        try {
            Result.Companion companion = Result.INSTANCE;
            synchronized (eVar.f17166b) {
                fo.d dVar = eVar.f17165a;
                if (dVar != null) {
                    dVar.release();
                }
                eVar.f17165a = null;
            }
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
