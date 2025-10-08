package c74;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f20241a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f20242b = new HashMap();

    public final void a(String mediaId, int i16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.SnsPredictDataReport", "setPredictStatsToReport >> " + mediaId + ", " + i16, null);
        f20242b.put(mediaId, Integer.valueOf(i16));
    }
}
