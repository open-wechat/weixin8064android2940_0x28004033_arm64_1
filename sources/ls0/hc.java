package ls0;

import com.tencent.maas.MJMaasCore;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class hc implements MJMaasCore.OnComplete {

    /* renamed from: a */
    public final /* synthetic */ String f299674a;

    /* renamed from: b */
    public final /* synthetic */ Continuation f299675b;

    /* renamed from: c */
    public final /* synthetic */ long f299676c;

    public hc(String str, Continuation continuation, long j16) {
        this.f299674a = str;
        this.f299675b = continuation;
        this.f299676c = j16;
    }

    @Override // com.tencent.maas.MJMaasCore.OnComplete
    public final void onComplete(MJError mJError) {
        pc.a(this.f299674a, mJError, this.f299675b, this.f299676c);
    }
}
