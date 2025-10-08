package xf4;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class k2 implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423086a;

    public k2(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423086a = walletSuccPageAwardWidget;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        WalletSuccPageAwardWidget walletSuccPageAwardWidget;
        fl5.c cVar;
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "load background_img_whole finish, url: %s, bitmap: %s", str, bitmap);
        if (bitmap == null || (cVar = (walletSuccPageAwardWidget = this.f423086a).f170707p) == null || x8.K0(cVar.f231578p) || !walletSuccPageAwardWidget.f170707p.f231578p.equals(str)) {
            return;
        }
        x3.h(new j2(this, bitmap));
    }
}
