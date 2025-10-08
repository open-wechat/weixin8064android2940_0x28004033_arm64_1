package qf4;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f336542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f336544f;

    public n(String str, Activity activity, boolean z16) {
        this.f336542d = str;
        this.f336543e = activity;
        this.f336544f = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.RealnameVerifyUtil", "showUploadCreditDialog click OK", null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f336542d);
        intent.putExtra("showShare", false);
        Activity activity = this.f336543e;
        r1.W(activity, intent);
        dialogInterface.dismiss();
        if (this.f336544f) {
            activity.finish();
        }
    }
}
