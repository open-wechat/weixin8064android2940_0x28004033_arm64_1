package kz3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class l implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final l f294731d = new l();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$showFeedDetailDialog$2");
        SnsMethodCalculate.markEndTimeMs("onCancel", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$showFeedDetailDialog$2");
    }
}
