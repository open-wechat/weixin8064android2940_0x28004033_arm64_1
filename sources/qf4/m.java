package qf4;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336541e;

    public m(boolean z16, Activity activity) {
        this.f336540d = z16;
        this.f336541e = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.RealnameVerifyUtil", "showUploadCreditDialog click cancel", null);
        dialogInterface.dismiss();
        if (this.f336540d) {
            this.f336541e.finish();
        }
    }
}
