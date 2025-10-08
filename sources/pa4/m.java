package pa4;

import bv4.n0;
import com.tencent.mm.plugin.updater.xlabupdater.XUpdateDownloadUI;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes9.dex */
public final class m implements t1 {

    /* renamed from: a */
    public final /* synthetic */ XUpdateDownloadUI f326206a;

    public m(XUpdateDownloadUI xUpdateDownloadUI) {
        this.f326206a = xUpdateDownloadUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        int i16 = XUpdateDownloadUI.f165441r;
        XUpdateDownloadUI xUpdateDownloadUI = this.f326206a;
        xUpdateDownloadUI.T6();
        c0 c0Var = c0.f326176a;
        String cdnUrl = xUpdateDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        ((wv.f) ((xv.x) n0.c(xv.x.class))).da(c0Var.g(cdnUrl));
        String cdnUrl2 = xUpdateDownloadUI.M6().f396253p;
        kotlin.jvm.internal.o.f(cdnUrl2, "cdnUrl");
        r4.H("MMKV_NAME_FILE_NAME").remove(cdnUrl2);
        r4.H("MMKV_NAME_MEDIA_ID").remove(cdnUrl2);
        xUpdateDownloadUI.finish();
    }
}
