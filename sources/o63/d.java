package o63;

import dm.n;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class d extends b {

    /* renamed from: d */
    public static final c f316884d = new c(null);

    /* renamed from: e */
    public static final int f316885e = Math.max(4, Runtime.getRuntime().availableProcessors());

    /* renamed from: f */
    public static final int f316886f = 4;

    /* renamed from: g */
    public static final long f316887g = 115964116992L;

    /* renamed from: c */
    public final n f316888c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String mediaId, String downloadUrl, n taskInfo) {
        super(mediaId, downloadUrl);
        o.g(mediaId, "mediaId");
        o.g(downloadUrl, "downloadUrl");
        o.g(taskInfo, "taskInfo");
        this.f316888c = taskInfo;
    }

    public String toString() {
        return "OnlineCdnSource mediaId:" + this.f316882a + " url:" + this.f316883b;
    }
}
