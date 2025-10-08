package pa4;

import com.tencent.mm.sdk.platformtools.r4;
import wq4.c96;

/* loaded from: classes9.dex */
public final class y implements q {
    @Override // pa4.q
    public void a(String mediaId, double d16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        r4.H("MMKV_NAME_XUPDATE_DOWNLOAD_PROGRESS").putInt(mediaId, (int) d16);
    }

    @Override // pa4.q
    public void b(String mediaId, String path) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(path, "path");
        r4.H("MMKV_NAME_XUPDATE_DOWNLOAD_PROGRESS").putInt(mediaId, 0);
    }

    @Override // pa4.q
    public void c(String mediaId, String msg) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        r4.H("MMKV_NAME_XUPDATE_DOWNLOAD_PROGRESS").putInt(mediaId, 0);
    }

    @Override // pa4.q
    public void d(String mediaId, c96 info) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(info, "info");
        r4.H("MMKV_NAME_XUPDATE_DOWNLOAD_PROGRESS").putInt(mediaId, 0);
    }
}
