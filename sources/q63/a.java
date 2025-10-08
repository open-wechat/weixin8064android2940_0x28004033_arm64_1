package q63;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import dm.g;
import dm.l;
import dm.n;
import hu0.c3;
import kotlin.jvm.internal.o;
import xv.w;

/* loaded from: classes14.dex */
public final class a implements b {
    @Override // q63.b
    public int a(String mediaId, g result) {
        o.g(mediaId, "mediaId");
        o.g(result, "result");
        return ((wv.a) ((w) n0.c(w.class))).Ba(mediaId, result);
    }

    @Override // q63.b
    public int b(String mediaId, long j16, long j17, int i16) {
        o.g(mediaId, "mediaId");
        ((wv.a) ((w) n0.c(w.class))).getClass();
        c3.Ka().getClass();
        return CdnLogic.requestVideoData(mediaId, j16, j17, i16);
    }

    @Override // q63.b
    public int c(l taskInfo, int i16) {
        o.g(taskInfo, "taskInfo");
        ((wv.a) ((w) n0.c(w.class))).getClass();
        return c3.Ka().j((n) taskInfo);
    }
}
