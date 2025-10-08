package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.instamovie.MJTaskTrace;

/* loaded from: classes6.dex */
public final class jc implements MJMoviePlayer.OnTaskProgress {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk5.r0 f299731a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f299732b;

    public jc(zk5.r0 r0Var, String str) {
        this.f299731a = r0Var;
        this.f299732b = str;
    }

    @Override // com.tencent.maas.instamovie.MJMoviePlayer.OnTaskProgress
    public final void onTaskProgress(float f16, MJTaskTrace mJTaskTrace) {
        if (((zk5.x) this.f299731a).g(Float.valueOf(f16)) instanceof zk5.b0) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", this.f299732b + " try send error " + f16, null);
        }
    }
}
