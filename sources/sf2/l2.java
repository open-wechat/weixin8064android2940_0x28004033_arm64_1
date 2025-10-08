package sf2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import java.util.concurrent.ConcurrentHashMap;
import pp2.qa;
import wq4.al2;

/* loaded from: classes2.dex */
public final class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m2 f355447d;

    /* renamed from: e */
    public final /* synthetic */ String f355448e;

    public l2(m2 m2Var, String str) {
        this.f355447d = m2Var;
        this.f355448e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2 m2Var = this.f355447d;
        ConcurrentHashMap concurrentHashMap = m2Var.f355469e;
        String str = this.f355448e;
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num == null || num.intValue() != 2) {
            if (num != null && num.intValue() == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpReportManager", "[tryCheckExposeReport] expose report with resume}", null);
                k2 k2Var = (k2) m2Var.f355467c.get(str);
                if (k2Var != null) {
                    ((yc2.h0) ((qa) bv4.n0.c(qa.class))).getClass();
                    yc2.d0 liveFeed = k2Var.f355440a;
                    kotlin.jvm.internal.o.g(liveFeed, "liveFeed");
                    yc2.h0.f433914m.h(liveFeed, k2Var.f355441b);
                    return;
                }
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveJumpReportManager", "[tryCheckExposeReport] expose report with pageSelected}", null);
        j2 j2Var = (j2) m2Var.f355468d.get(str);
        if (j2Var != null) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            int i16 = j2Var.f355423b;
            FeedData feedData = j2Var.f355425d;
            al2 al2Var = j2Var.f355426e;
            ((yc2.h0) qaVar).getClass();
            yc2.u1 actionType = j2Var.f355422a;
            kotlin.jvm.internal.o.g(actionType, "actionType");
            String commentscene = j2Var.f355424c;
            kotlin.jvm.internal.o.g(commentscene, "commentscene");
            yc2.h0.f433914m.i(actionType, i16, commentscene, feedData, al2Var);
        }
    }
}
