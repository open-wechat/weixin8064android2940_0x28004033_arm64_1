package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.MJTaskTrace;

/* loaded from: classes6.dex */
public final class dc implements MJMovieSession.OnTaskProgress {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk5.r0 f299531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f299532b;

    public dc(zk5.r0 r0Var, String str) {
        this.f299531a = r0Var;
        this.f299532b = str;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnTaskProgress
    public final void onTaskProgress(float f16, MJTaskTrace mJTaskTrace) {
        if (((zk5.x) this.f299531a).g(Float.valueOf(f16)) instanceof zk5.b0) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", this.f299532b + " try send error " + f16, null);
        }
    }
}
