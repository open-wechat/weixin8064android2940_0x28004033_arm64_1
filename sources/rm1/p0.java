package rm1;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f347063d = new p0();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16322, 12);
    }
}
