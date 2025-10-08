package cn2;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;

/* loaded from: classes10.dex */
public final class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f25495d;

    public v(w wVar) {
        this.f25495d = wVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1371L, 195L, (2 & 2) != 0 ? 1L : 0L, false);
        Context context = this.f25495d.f25496g.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        ((MMRecordUI) context).Q6();
    }
}
