package bh3;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f16068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3 f16069e;

    public o3(p3 p3Var, Bundle bundle) {
        this.f16069e = p3Var;
        this.f16068d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = this.f16068d;
        int i16 = bundle.getInt("err_type");
        int i17 = bundle.getInt("err_type");
        String string = bundle.getString("err_msg");
        boolean zK0 = x8.K0(string);
        p3 p3Var = this.f16069e;
        if (zK0) {
            string = p3Var.f16079d.getString(R.string.hkf);
        }
        if (i16 != 0 || i17 != 0) {
            co.a.makeText(p3Var.f16079d, string, 1).show();
            return;
        }
        p3Var.f16079d.f145724u.setEnabled(false);
        p3Var.f16079d.f145724u.setText(R.string.f48568hs2);
        p3Var.f16079d.f145724u.setTextColor(-7829368);
        ReadMailUI readMailUI = p3Var.f16079d;
        readMailUI.f145724u.setCompoundDrawablesWithIntrinsicBounds(is4.a.i(readMailUI, R.drawable.bms), (Drawable) null, (Drawable) null, (Drawable) null);
        p3Var.f16079d.M6();
    }
}
