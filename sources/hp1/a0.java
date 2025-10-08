package hp1;

import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;

/* loaded from: classes10.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263857d;

    public a0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        this.f263857d = collectCreateQRCodeNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CollectCreateQRCodeNewUI collectCreateQRCodeNewUI = this.f263857d;
        if (collectCreateQRCodeNewUI.f90965m == 2 && collectCreateQRCodeNewUI.isHandleAutoShowNormalStWcKb()) {
            collectCreateQRCodeNewUI.showNormalStWcKb();
        }
    }
}
