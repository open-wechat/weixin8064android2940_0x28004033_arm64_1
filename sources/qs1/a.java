package qs1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.ui.FileDownloadConfirmUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ long f339459d;

    public a(FileDownloadConfirmUI fileDownloadConfirmUI, long j16) {
        this.f339459d = j16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r0 r0VarI = r0.i();
        long j16 = this.f339459d;
        r0VarI.t(j16);
        m2.j("MicroMsg.FileDownloadConfirmUI", "Remove task: %d", Long.valueOf(j16));
    }
}
