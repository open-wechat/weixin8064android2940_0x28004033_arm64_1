package qf4;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bundle f336515d;

    /* renamed from: e */
    public final /* synthetic */ int f336516e;

    /* renamed from: f */
    public final /* synthetic */ Activity f336517f;

    /* renamed from: g */
    public final /* synthetic */ boolean f336518g;

    public d(Bundle bundle, int i16, Activity activity, boolean z16) {
        this.f336515d = bundle;
        this.f336516e = i16;
        this.f336517f = activity;
        this.f336518g = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.RealnameVerifyUtil", "showUploadCreditDialog click OK", null);
        m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog click OK", null);
        Bundle bundle = this.f336515d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("real_name_verify_mode", 0);
        int i17 = this.f336516e;
        bundle.putInt("entry_scene", i17);
        bundle.putBoolean("key_from_set_pwd", true);
        Activity activity = this.f336517f;
        com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle, null);
        r1.t0(19, 1, x8.i1(), i17);
        dialogInterface.dismiss();
        if (this.f336518g) {
            activity.finish();
        }
    }
}
