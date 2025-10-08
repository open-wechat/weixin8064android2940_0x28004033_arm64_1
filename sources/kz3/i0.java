package kz3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class i0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f294722d = new i0();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveGroupClick$click$1");
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveGroupClick$click$1");
    }
}
