package pa4;

import com.tencent.mm.plugin.updater.xlabupdater.DialogDownloadUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import wq4.c96;

/* loaded from: classes9.dex */
public final class b implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogDownloadUI f326172a;

    public b(DialogDownloadUI dialogDownloadUI) {
        this.f326172a = dialogDownloadUI;
    }

    @Override // pa4.q
    public void a(String mediaId, double d16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.XUpdate.DialogDownloadUI", "onDownloadProgress: " + d16, null);
        c0 c0Var = c0.f326176a;
        DialogDownloadUI dialogDownloadUI = this.f326172a;
        String cdnUrl = dialogDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        c0Var.i(cdnUrl, 1);
        dialogDownloadUI.O6(d16);
    }

    @Override // pa4.q
    public void b(String mediaId, String path) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("MicroMsg.XUpdate.DialogDownloadUI", "onDownloadSuccess: ".concat(path), null);
        c0 c0Var = c0.f326176a;
        DialogDownloadUI dialogDownloadUI = this.f326172a;
        String cdnUrl = dialogDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        c0Var.i(cdnUrl, 2);
        dialogDownloadUI.P6(dialogDownloadUI.M6());
    }

    @Override // pa4.q
    public void c(String mediaId, String msg) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.XUpdate.DialogDownloadUI", "onDownloadFail: ".concat(msg), null);
        c0 c0Var = c0.f326176a;
        DialogDownloadUI dialogDownloadUI = this.f326172a;
        String cdnUrl = dialogDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        c0Var.i(cdnUrl, 0);
        String cdnUrl2 = dialogDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl2, "cdnUrl");
        r4.H("MMKV_NAME_FILE_NAME").remove(cdnUrl2);
        r4.H("MMKV_NAME_MEDIA_ID").remove(cdnUrl2);
        dialogDownloadUI.N6(msg);
    }

    @Override // pa4.q
    public void d(String mediaId, c96 info) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(info, "info");
        c0 c0Var = c0.f326176a;
        DialogDownloadUI dialogDownloadUI = this.f326172a;
        String cdnUrl = dialogDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        c0Var.i(cdnUrl, 4);
        dialogDownloadUI.R6(mediaId, info);
    }
}
