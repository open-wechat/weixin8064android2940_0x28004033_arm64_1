package m00;

import com.tencent.mm.plugin.finder.storage.ld0;
import dz0.d2;
import dz0.pa;
import gl.s3;
import wq4.al2;

/* loaded from: classes2.dex */
public interface h0 extends bv4.m {
    static com.tencent.mm.modelbase.i M9(h0 h0Var, long j16, String str, int i16, int i17, String feedUsername, boolean z16, com.tencent.mm.protobuf.g gVar, s3 s3Var, long j17, String str2, boolean z17, boolean z18, String str3, al2 al2Var, int i18, String str4, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cgiGetFinderFeedComment");
        }
        boolean z19 = (i19 & 32) != 0 ? false : z16;
        com.tencent.mm.protobuf.g gVar2 = (i19 & 64) != 0 ? null : gVar;
        s3 s3Var2 = (i19 & 128) == 0 ? s3Var : null;
        long j18 = (i19 & 256) != 0 ? 0L : j17;
        String username = (i19 & 512) != 0 ? "" : str2;
        boolean z26 = (i19 & 1024) != 0 ? true : z17;
        boolean z27 = (i19 & 2048) != 0 ? false : z18;
        String encryptedObjectId = (i19 & 4096) != 0 ? "" : str3;
        int i26 = (i19 & 16384) != 0 ? 6 : i18;
        String clientUdfKv = (i19 & 32768) != 0 ? "" : str4;
        ((j00.m) h0Var).getClass();
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        kotlin.jvm.internal.o.g(clientUdfKv, "clientUdfKv");
        return ((d2) ((pa) bv4.n0.c(pa.class))).da(j16, str, i16, i17, feedUsername, z19, gVar2, (ld0) s3Var2, j18, username, z26, z27, encryptedObjectId, al2Var, i26, clientUdfKv);
    }
}
