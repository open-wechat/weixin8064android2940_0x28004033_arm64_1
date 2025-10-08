package cg3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class n implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final n f23686d = new n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            m2.e("NewBizInfoSettingJsApiUIC", "showProgressDlg onCancel exp: %s ", e16.getLocalizedMessage());
        }
    }
}
