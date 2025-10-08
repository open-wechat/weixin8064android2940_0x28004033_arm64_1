package hp1;

import android.app.Activity;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes6.dex */
public class u5 implements com.tencent.mm.plugin.lite.api.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f264106a;

    public u5(WalletCollectQrCodeUI walletCollectQrCodeUI, Activity activity) {
        this.f264106a = activity;
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void fail(String str, int i16) {
    }

    @Override // com.tencent.mm.plugin.lite.api.h
    public void success(WxaLiteAppInfo wxaLiteAppInfo, int i16) {
        Activity activity = this.f264106a;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ld(activity, "wxalite190b0cf18204487696c6d9890f89c090@pay", "", "preloadLiteApp");
    }
}
