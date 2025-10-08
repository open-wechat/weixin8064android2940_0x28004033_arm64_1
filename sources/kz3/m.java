package kz3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f294735d;

    /* renamed from: e */
    public final /* synthetic */ StringBuilder f294736e;

    public m(o oVar, StringBuilder sb6) {
        this.f294735d = oVar;
        this.f294736e = sb6;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$showFeedDetailDialog$3");
        Object systemService = this.f294735d.b().getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, this.f294736e.toString()));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveAvatarClick$showFeedDetailDialog$3");
    }
}
