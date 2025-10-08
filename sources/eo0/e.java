package eo0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.c0;

/* loaded from: classes12.dex */
public final class e implements com.tencent.maas.speech.c {

    /* renamed from: a */
    public final /* synthetic */ j f222374a;

    /* renamed from: b */
    public final /* synthetic */ ko0.p f222375b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f222376c;

    /* renamed from: d */
    public final /* synthetic */ c0 f222377d;

    public e(j jVar, ko0.p pVar, di5.l lVar, c0 c0Var) {
        this.f222374a = jVar;
        this.f222375b = pVar;
        this.f222376c = lVar;
        this.f222377d = c0Var;
    }

    @Override // com.tencent.maas.speech.c
    public void a(MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, MJError mJError) {
        c0 c0Var = this.f222377d;
        synchronized (this) {
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            j jVar = this.f222374a;
            Object obj = this.f222375b.f291805d;
            ReentrantLock reentrantLock = jVar.f222393c;
            reentrantLock.lock();
            try {
                jVar.f222396f.remove(obj);
                Runnable runnable = (Runnable) jVar.f222397g.remove(obj);
                if (runnable != null) {
                    jVar.f222394d.removeCallbacksAndMessages(runnable);
                }
                if (mJError == null && mJAsyncSpeechSubmitResponseInfo != null) {
                    this.f222376c.invoke(mJAsyncSpeechSubmitResponseInfo);
                    return;
                }
                StringBuilder sb6 = new StringBuilder("onComplete: message ");
                sb6.append(mJError != null ? mJError.message : null);
                m2.e("MJTTSTaskExecutor", sb6.toString(), null);
                a aVar = this.f222374a.f222392b;
                ko0.p pVar = this.f222375b;
                ((ho0.r) aVar).b(pVar.f291805d, pVar.f291803b);
                this.f222376c.invoke(null);
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
