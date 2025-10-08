package cs3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f205779d;

    public i1(k1 k1Var) {
        this.f205779d = k1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask$resumeTask$1$2");
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.OperateDownloadTask", "the user cancel the resume", null);
        k1 k1Var = this.f205779d;
        k1Var.b(bs3.d.k(k1Var, -1, "cancel", null, 4, null));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask$resumeTask$1$2");
    }
}
