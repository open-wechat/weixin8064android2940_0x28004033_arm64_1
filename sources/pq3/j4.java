package pq3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class j4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f329981d;

    public j4(di5.a aVar) {
        this.f329981d = aVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.SnsStarUIHelper$showCancelStarAlbert$1");
        dialogInterface.dismiss();
        this.f329981d.invoke();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.SnsStarUIHelper$showCancelStarAlbert$1");
    }
}
