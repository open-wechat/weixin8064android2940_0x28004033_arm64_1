package tz3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f368318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f368319e;

    public c(d dVar, StringBuilder sb6) {
        this.f368318d = dVar;
        this.f368319e = sb6;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet$printMediaInfo$2");
        d dVar = this.f368318d;
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet");
        Object systemService = dVar.f368324h2.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, this.f368319e.toString()));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleDebugSheet$printMediaInfo$2");
    }
}
