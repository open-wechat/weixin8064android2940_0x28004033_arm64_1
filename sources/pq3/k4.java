package pq3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class k4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final k4 f329994d = new k4();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.SnsStarUIHelper$showCancelStarAlbert$2");
        dialogInterface.dismiss();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.SnsStarUIHelper$showCancelStarAlbert$2");
    }
}
