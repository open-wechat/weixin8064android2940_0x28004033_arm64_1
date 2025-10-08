package hp1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectCreateQRCodeNewUI f264123d;

    public x(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI) {
        this.f264123d = collectCreateQRCodeNewUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.x3.i(new w(this), 200L);
    }
}
