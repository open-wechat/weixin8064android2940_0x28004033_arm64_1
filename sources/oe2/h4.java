package oe2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes4.dex */
public final class h4 {
    public h4(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        long[] jArr = new long[3];
        CdnLogic.queryDownloadedSize(mediaId, jArr);
        long j16 = jArr[0];
        long j17 = jArr[1];
        if (j16 == j17 && j17 == jArr[2]) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.VideoDownloader", "[checkFinishValid] mediaId=" + mediaId + ' ' + jArr[0] + ':' + jArr[1] + ':' + jArr[2], null);
        return false;
    }
}
