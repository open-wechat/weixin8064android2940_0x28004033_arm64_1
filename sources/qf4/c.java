package qf4;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336514e;

    public c(boolean z16, Activity activity) {
        this.f336513d = z16;
        this.f336514e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.RealnameVerifyUtil", "showUploadCreditDialog click cancel", null);
        dialogInterface.dismiss();
        if (this.f336513d) {
            this.f336514e.finish();
        }
    }
}
