package vk4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class g implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final g f383998d = new g();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            m2.e("MicroMsg.ToastUtil", "showProgressDlg onCancel exp: %s ", e16.getLocalizedMessage());
        }
    }
}
