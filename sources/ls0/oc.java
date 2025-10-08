package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class oc implements MJMovieSession.OnComplete {

    /* renamed from: a */
    public final /* synthetic */ String f299901a;

    /* renamed from: b */
    public final /* synthetic */ Continuation f299902b;

    /* renamed from: c */
    public final /* synthetic */ long f299903c;

    public oc(String str, Continuation continuation, long j16) {
        this.f299901a = str;
        this.f299902b = continuation;
        this.f299903c = j16;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnComplete
    public final void onComplete(MJError mJError) {
        pc.a(this.f299901a, mJError, this.f299902b, this.f299903c);
    }
}
