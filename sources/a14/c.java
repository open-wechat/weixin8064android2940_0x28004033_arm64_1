package a14;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final c f576d = new c();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoUIHelper$showEditLiveAlert$1");
        dialogInterface.dismiss();
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoUIHelper$showEditLiveAlert$1");
    }
}
