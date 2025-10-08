package c74;

import com.tencent.mm.autogen.mmdata.rpt.MomentsVideoDownloadSourceStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import oh5.f0;
import rd5.t0;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f20288a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f20289b = new HashMap();

    public final MomentsVideoDownloadSourceStruct a(String str) {
        return (MomentsVideoDownloadSourceStruct) f20289b.get(str);
    }

    public final void b(String mediaId, String feedId, int i16, boolean z16, boolean z17, int i17, String previewReqFlag, int i18, long j16, int i19, boolean z18, int i26, boolean z19) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(previewReqFlag, "previewReqFlag");
        e(new g(mediaId, feedId, i16, z16, z17, i17, previewReqFlag, j16, i19, i18, z18, i26, z19));
    }

    public final void d(String mediaId) {
        f0 f0Var;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        MomentsVideoDownloadSourceStruct momentsVideoDownloadSourceStructA = a(mediaId);
        if (momentsVideoDownloadSourceStructA != null) {
            m2.j("MicroMsg.SnsVideoDownloadReporter", "setVideoViewClick >> " + mediaId + ", " + momentsVideoDownloadSourceStructA.N, null);
            momentsVideoDownloadSourceStructA.N = momentsVideoDownloadSourceStructA.N + 1;
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.SnsVideoDownloadReporter", "setVideoViewClick >> " + mediaId + " but data is no find", null);
        }
    }

    public final void e(di5.a aVar) {
        ((t0) t0.f344539d).h(new t(aVar), "SnsVideoReportThread");
    }
}
