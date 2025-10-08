package cs3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f205736d;

    public b(e eVar) {
        this.f205736d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$doAction$3$2");
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdJs.Download", "the user cancel the download", null);
        e eVar = this.f205736d;
        eVar.b(bs3.d.k(eVar, -1, "cancel", null, 4, null));
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$doAction$3$2");
    }
}
