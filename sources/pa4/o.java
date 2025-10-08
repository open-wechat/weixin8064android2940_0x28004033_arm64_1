package pa4;

import com.tencent.mm.plugin.updater.xlabupdater.XUpdateDownloadUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import s65.a1;

/* loaded from: classes9.dex */
public final class o implements t1 {

    /* renamed from: a */
    public final /* synthetic */ XUpdateDownloadUI f326208a;

    public o(XUpdateDownloadUI xUpdateDownloadUI) {
        this.f326208a = xUpdateDownloadUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        int i16 = XUpdateDownloadUI.f165441r;
        XUpdateDownloadUI xUpdateDownloadUI = this.f326208a;
        xUpdateDownloadUI.getClass();
        m2.j("MicroMsg.XUpdate.XUpdateDownloadUI", "hideToDownloadDialog: ", null);
        a1.f(new j(xUpdateDownloadUI));
        xUpdateDownloadUI.finish();
    }
}
