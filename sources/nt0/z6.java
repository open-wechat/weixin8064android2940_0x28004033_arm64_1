package nt0;

import java.util.concurrent.Future;

/* loaded from: classes13.dex */
public class z6 implements de5.h, de5.d {

    /* renamed from: d */
    public boolean f314569d = true;

    /* renamed from: e */
    public c7 f314570e = null;

    /* renamed from: f */
    public int f314571f = 0;

    /* renamed from: g */
    public Future f314572g;

    /* renamed from: h */
    public final /* synthetic */ d7 f314573h;

    public z6(d7 d7Var) {
        this.f314573h = d7Var;
    }

    public final boolean a() {
        return this.f314571f == 0;
    }

    public final boolean b(int i16) {
        return this.f314573h.f314168b && this.f314571f < 15 && (i16 == 301 || i16 == 302);
    }

    @Override // de5.d
    public void f(Future future) {
        this.f314572g = future;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "GetPicService_getPic";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0356 A[Catch: Exception -> 0x035c, TryCatch #6 {Exception -> 0x035c, blocks: (B:488:0x0351, B:490:0x0356, B:491:0x0359), top: B:559:0x0351 }] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x03bb A[Catch: all -> 0x03f7, TryCatch #8 {all -> 0x03f7, blocks: (B:520:0x03b4, B:522:0x03bb, B:524:0x03c3, B:525:0x03ca, B:527:0x03ce, B:529:0x03d2), top: B:563:0x03b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:527:0x03ce A[Catch: all -> 0x03f7, TryCatch #8 {all -> 0x03f7, blocks: (B:520:0x03b4, B:522:0x03bb, B:524:0x03c3, B:525:0x03ca, B:527:0x03ce, B:529:0x03d2), top: B:563:0x03b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:532:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x03ea A[Catch: Exception -> 0x03f2, TryCatch #5 {Exception -> 0x03f2, blocks: (B:531:0x03e5, B:533:0x03ea, B:535:0x03ef), top: B:557:0x03e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x03ef A[Catch: Exception -> 0x03f2, TRY_LEAVE, TryCatch #5 {Exception -> 0x03f2, blocks: (B:531:0x03e5, B:533:0x03ea, B:535:0x03ef), top: B:557:0x03e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0406 A[Catch: Exception -> 0x040e, TryCatch #14 {Exception -> 0x040e, blocks: (B:543:0x0401, B:545:0x0406, B:547:0x040b), top: B:569:0x0401 }] */
    /* JADX WARN: Removed duplicated region for block: B:547:0x040b A[Catch: Exception -> 0x040e, TRY_LEAVE, TryCatch #14 {Exception -> 0x040e, blocks: (B:543:0x0401, B:545:0x0406, B:547:0x040b), top: B:569:0x0401 }] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x03e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0401 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27, types: [com.tencent.mm.network.g2] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v31, types: [com.tencent.mm.network.h2] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v35, types: [int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.z6.run():void");
    }
}
