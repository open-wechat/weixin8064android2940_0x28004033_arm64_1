package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f299846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJAsyncTaskInfo f299847e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a0 a0Var, MJAsyncTaskInfo mJAsyncTaskInfo) {
        super(1);
        this.f299846d = a0Var;
        this.f299847e = mJAsyncTaskInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMoviePlayer.OnComplete it = (MJMoviePlayer.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = this.f299846d.f299419c;
        StringBuilder sb6 = new StringBuilder("startWithClipBundleId: cancel, ");
        MJAsyncTaskInfo mJAsyncTaskInfo = this.f299847e;
        sb6.append(mJAsyncTaskInfo != null ? Long.valueOf(mJAsyncTaskInfo.f29556b) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return null;
    }
}
