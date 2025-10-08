package o63;

import dm.n;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {
    public c(i iVar) {
    }

    public final n a(String mediaId, String url, String path) {
        o.g(mediaId, "mediaId");
        o.g(url, "url");
        o.g(path, "path");
        n nVar = new n();
        nVar.f214947d = "task_FinderUtil";
        nVar.field_mediaId = mediaId;
        nVar.D1 = url;
        nVar.A = 60;
        nVar.B = 60;
        nVar.f214980y1 = 1;
        nVar.W = 8;
        nVar.field_fullpath = path;
        nVar.Z = d.f316885e;
        nVar.U = d.f316887g;
        nVar.Y = d.f316886f;
        nVar.K1 = "finder-live-ad-video";
        return nVar;
    }
}
