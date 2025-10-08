package cs3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f205768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f205769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.s1 f205770f;

    public h1(k1 k1Var, long j16, hx.s1 s1Var) {
        this.f205768d = k1Var;
        this.f205769e = j16;
        this.f205770f = s1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask$resumeTask$1$1");
        dialogInterface.dismiss();
        SnsMethodCalculate.markStartTimeMs("access$resume", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask");
        this.f205768d.p(this.f205769e, this.f205770f);
        SnsMethodCalculate.markEndTimeMs("access$resume", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask$resumeTask$1$1");
    }
}
