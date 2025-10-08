package o63;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String mediaId, String filePath) {
        super(mediaId, filePath);
        o.g(mediaId, "mediaId");
        o.g(filePath, "filePath");
    }

    public String toString() {
        return "LocalMediaSource mediaId:" + this.f316882a + " filePath:" + this.f316883b;
    }
}
