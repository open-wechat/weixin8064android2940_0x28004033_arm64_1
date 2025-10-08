package o35;

import androidx.recyclerview.widget.w2;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final w2 f316384d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f316385e;

    /* renamed from: f, reason: collision with root package name */
    public final int f316386f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f316387g;

    /* renamed from: h, reason: collision with root package name */
    public final String f316388h;

    /* renamed from: i, reason: collision with root package name */
    public final long f316389i;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicLong f316390m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f316391n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o f316392o;

    public g(o oVar, w2 recycler, ArrayList window, int i16, boolean z16, String source, long j16, AtomicLong validToken, AtomicBoolean cancelTag, int i17, kotlin.jvm.internal.i iVar) {
        cancelTag = (i17 & 128) != 0 ? new AtomicBoolean() : cancelTag;
        kotlin.jvm.internal.o.g(recycler, "recycler");
        kotlin.jvm.internal.o.g(window, "window");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(validToken, "validToken");
        kotlin.jvm.internal.o.g(cancelTag, "cancelTag");
        this.f316392o = oVar;
        this.f316384d = recycler;
        this.f316385e = window;
        this.f316386f = i16;
        this.f316387g = z16;
        this.f316388h = source;
        this.f316389i = j16;
        this.f316390m = validToken;
        this.f316391n = cancelTag;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|93|3|4|(8:7|83|8|9|(5:89|11|12|13|14)(12:18|97|19|(4:91|21|22|23)(4:95|27|(2:50|100)(7:32|33|87|34|(1:36)(2:37|(2:39|(1:41)(1:42))(1:43))|44|(2:46|102)(1:101))|51)|52|53|58|68|69|(1:71)|72|(4:74|(1:76)(1:77)|78|103)(2:79|80))|24|85|5)|99|59|81|60|69|(0)|72|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0260  */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 611
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o35.g.run():void");
    }
}
