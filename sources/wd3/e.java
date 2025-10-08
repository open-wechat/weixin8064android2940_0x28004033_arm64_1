package wd3;

import android.content.Intent;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;
import com.tencent.mm.wallet_core.ui.r1;
import tw4.c1;

/* loaded from: classes10.dex */
public class e implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallOrderDetailInfoUI f391220a;

    public e(MallOrderDetailInfoUI mallOrderDetailInfoUI) {
        this.f391220a = mallOrderDetailInfoUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        MallOrderDetailInfoUI mallOrderDetailInfoUI = this.f391220a;
        String str = mallOrderDetailInfoUI.f144030i.f144022e;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("pay_channel", 1);
        r1.W(mallOrderDetailInfoUI, intent);
    }
}
