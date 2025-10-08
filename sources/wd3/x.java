package wd3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.order.ui.MallOrderTransactionInfoUI;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderTransactionInfoUI f391258d;

    public x(MallOrderTransactionInfoUI mallOrderTransactionInfoUI) {
        this.f391258d = mallOrderTransactionInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f391258d.finish();
    }
}
