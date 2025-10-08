package xf4;

import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes10.dex */
public class e2 implements xu0.k {

    /* renamed from: a */
    public final /* synthetic */ WalletSuccPageAwardWidget f423047a;

    public e2(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423047a = walletSuccPageAwardWidget;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        WalletSuccPageAwardWidget walletSuccPageAwardWidget;
        fl5.i iVar;
        m2.j("MicroMsg.WalletSuccPageAwardWidget", "load background_img finish, url: %s, bitmap: %s", str, bitmap);
        if (bitmap == null || (iVar = (walletSuccPageAwardWidget = this.f423047a).f170708q) == null || x8.K0(iVar.f231617g) || !walletSuccPageAwardWidget.f170708q.f231617g.equals(str)) {
            return;
        }
        walletSuccPageAwardWidget.getClass();
        int[] iArr = {(bitmap.getWidth() / 2) - 3, (bitmap.getWidth() / 2) + 3};
        int[] iArr2 = {(bitmap.getHeight() / 2) - 3, (bitmap.getHeight() / 2) + 3};
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(84).order(ByteOrder.nativeOrder());
        byteBufferOrder.put((byte) 1);
        byteBufferOrder.put((byte) 2);
        byteBufferOrder.put((byte) 2);
        byteBufferOrder.put((byte) 9);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(iArr[0]);
        byteBufferOrder.putInt(iArr[1]);
        byteBufferOrder.putInt(iArr2[0]);
        byteBufferOrder.putInt(iArr2[1]);
        for (int i16 = 0; i16 < 9; i16++) {
            byteBufferOrder.putInt(1);
        }
        x3.h(new d2(this, new NinePatchDrawable(walletSuccPageAwardWidget.getResources(), new NinePatch(bitmap, byteBufferOrder.array(), "widget_bg"))));
    }
}
