package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.MJTaskTrace;
import java.util.concurrent.CancellationException;

/* loaded from: classes6.dex */
public final class yb implements MJMovieSession.OnTaskProgress {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk5.r0 f300193a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f300194b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f300195c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f300196d;

    public yb(zk5.r0 r0Var, String str, boolean z16, kotlinx.coroutines.q qVar) {
        this.f300193a = r0Var;
        this.f300194b = str;
        this.f300195c = z16;
        this.f300196d = qVar;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnTaskProgress
    public final void onTaskProgress(float f16, MJTaskTrace mJTaskTrace) {
        Object objG = ((zk5.x) this.f300193a).g(Float.valueOf(f16));
        if (objG instanceof zk5.b0) {
            StringBuilder sb6 = new StringBuilder();
            String str = this.f300194b;
            sb6.append(str);
            sb6.append(" try send error ");
            sb6.append(f16);
            sb6.append(", ");
            sb6.append(zk5.c0.a(objG));
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", sb6.toString(), null);
            if (this.f300195c && (zk5.c0.a(objG) instanceof CancellationException)) {
                com.tencent.mm.sdk.platformtools.m2.s("MaasFuncUtils", str + " handleCancelExceptionOnProgress", null);
                kotlinx.coroutines.p.a(this.f300196d, null, 1, null);
            }
        }
    }
}
