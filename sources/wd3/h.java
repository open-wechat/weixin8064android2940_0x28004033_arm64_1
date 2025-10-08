package wd3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;

/* loaded from: classes10.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallOrderDetailInfoUI f391223d;

    public h(MallOrderDetailInfoUI mallOrderDetailInfoUI) {
        this.f391223d = mallOrderDetailInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f391223d.finish();
    }
}
