package pa4;

import com.tencent.mm.plugin.updater.xlabupdater.XUpdateDownloadUI;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ XUpdateDownloadUI f326202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(XUpdateDownloadUI xUpdateDownloadUI) {
        super(0);
        this.f326202d = xUpdateDownloadUI;
    }

    @Override // di5.a
    public Object invoke() {
        XUpdateDownloadUI xUpdateDownloadUI = this.f326202d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = xUpdateDownloadUI.f165444n;
        if (g0Var != null) {
            g0Var.hide();
        }
        xUpdateDownloadUI.f165444n = null;
        return oh5.f0.f319900a;
    }
}
