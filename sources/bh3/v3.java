package bh3;

import android.os.Bundle;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public class v3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f16136d;

    /* renamed from: e */
    public final /* synthetic */ w3 f16137e;

    public v3(w3 w3Var, Bundle bundle) {
        this.f16137e = w3Var;
        this.f16136d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3 w3Var = this.f16137e;
        Bundle bundle = this.f16136d;
        if (bundle != null) {
            w3Var.f16142d.G = bundle.getInt("download_status");
            w3Var.f16142d.H = bundle.getString("download_apk_path", "");
        }
        ReadMailUI readMailUI = w3Var.f16142d;
        if (readMailUI.G == 3 && w6.k(readMailUI.H)) {
            ReadMailUI readMailUI2 = w3Var.f16142d;
            readMailUI2.f145710J = 2;
            readMailUI2.N6();
        }
    }
}
