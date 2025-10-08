package pa4;

import com.tencent.mm.plugin.updater.xlabupdater.XUpdateDownloadUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import java.io.IOException;
import s65.a1;

/* loaded from: classes9.dex */
public final class n implements t1 {

    /* renamed from: a */
    public final /* synthetic */ XUpdateDownloadUI f326207a;

    public n(XUpdateDownloadUI xUpdateDownloadUI) {
        this.f326207a = xUpdateDownloadUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws IOException {
        XUpdateDownloadUI xUpdateDownloadUI = this.f326207a;
        xUpdateDownloadUI.S6();
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "hideToDownloadDialog: ", null);
        a1.f(new j(xUpdateDownloadUI));
        xUpdateDownloadUI.U6();
    }
}
