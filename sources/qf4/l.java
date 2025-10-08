package qf4;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f336535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f336536e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f336537f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f336538g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f336539h;

    public l(Bundle bundle, int i16, int i17, Activity activity, int i18) {
        this.f336535d = bundle;
        this.f336536e = i16;
        this.f336537f = i17;
        this.f336538g = activity;
        this.f336539h = i18;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.RealnameVerifyUtil", "showRealnameDialog click OK", null);
        Bundle bundle = this.f336535d;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt("real_name_verify_mode", this.f336536e);
        int i17 = this.f336537f;
        bundle.putInt("entry_scene", i17);
        com.tencent.mm.wallet_core.a.j(this.f336538g, com.tencent.mm.plugin.wallet_core.id_verify.a.class, bundle, null);
        int i18 = this.f336539h;
        r1.t0(i18 == 1 ? 9 : i18 == 2 ? 12 : 0, 1, x8.i1(), i17);
        dialogInterface.dismiss();
    }
}
