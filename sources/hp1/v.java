package hp1;

import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class v implements tw4.a1 {

    /* renamed from: a */
    public final /* synthetic */ CollectCreateQRCodeNewUI f264107a;

    public v(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        this.f264107a = collectCreateQRCodeNewUI;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        boolean zK0 = x8.K0(charSequence.toString());
        CollectCreateQRCodeNewUI collectCreateQRCodeNewUI = this.f264107a;
        if (zK0) {
            collectCreateQRCodeNewUI.f90963h = "";
            collectCreateQRCodeNewUI.N6();
        } else {
            collectCreateQRCodeNewUI.f90963h = charSequence.toString();
            collectCreateQRCodeNewUI.N6();
        }
        com.tencent.mm.sdk.platformtools.x3.i(new u(this), 200L);
        return true;
    }
}
