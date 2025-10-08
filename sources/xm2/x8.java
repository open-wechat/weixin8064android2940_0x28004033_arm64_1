package xm2;

import com.tencent.mars.cdn.CdnLogic;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes14.dex */
public final class x8 implements s64.a {

    /* renamed from: a */
    public final /* synthetic */ y8 f425276a;

    public x8(y8 y8Var) {
        this.f425276a = y8Var;
    }

    @Override // s64.a
    public void a(String mediaId, int i16, dm.n nVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        y8 y8Var = this.f425276a;
        if (y8Var.f425306b.size() > 50) {
            ConcurrentSkipListMap concurrentSkipListMap = y8Var.f425306b;
            concurrentSkipListMap.remove(concurrentSkipListMap.firstKey());
        }
        w8 w8Var = (w8) y8Var.f425306b.get(mediaId);
        if (w8Var != null) {
            w8Var.f425256a++;
        } else {
            y8Var.f425306b.put(mediaId, new w8(1, 0, 0, 0L));
        }
    }

    @Override // s64.a
    public void b(String mediaId, int i16, dm.n task, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(task, "task");
        long[] jArr = new long[3];
        CdnLogic.queryDownloadedSize(mediaId, jArr);
        w8 w8Var = (w8) this.f425276a.f425306b.get(mediaId);
        if (w8Var != null) {
            w8Var.f425258c++;
            w8Var.f425259d = jArr[0];
        }
    }

    @Override // s64.a
    public void c(String mediaId, int i16, dm.g gVar) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        w8 w8Var = (w8) this.f425276a.f425306b.get(mediaId);
        if (w8Var != null) {
            w8Var.f425257b++;
        }
    }

    @Override // s64.a
    public void f(String mediaId, long j16, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        w8 w8Var = (w8) this.f425276a.f425306b.get(mediaId);
        if (w8Var != null) {
            w8Var.f425259d = j16;
        }
    }
}
