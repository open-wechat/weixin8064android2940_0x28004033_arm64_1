package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f299808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a0 a0Var, String str) {
        super(2);
        this.f299808d = a0Var;
        this.f299809e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJMoviePlayer.OnTaskProgress onProgress = (MJMoviePlayer.OnTaskProgress) obj;
        MJMoviePlayer.OnComplete onComplete = (MJMoviePlayer.OnComplete) obj2;
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        a0 a0Var = this.f299808d;
        String str = a0Var.f299419c;
        StringBuilder sb6 = new StringBuilder("startWithClipBundleId ");
        String str2 = this.f299809e;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        return a0Var.f299417a.openWithClipBundle(str2, onProgress, new l(a0Var, onComplete));
    }
}
