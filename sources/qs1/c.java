package qs1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.downloader.ui.FileDownloadConfirmUI;

/* loaded from: classes9.dex */
public class c implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ FileDownloadConfirmUI f339463d;

    public c(FileDownloadConfirmUI fileDownloadConfirmUI) {
        this.f339463d = fileDownloadConfirmUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f339463d.finish();
    }
}
