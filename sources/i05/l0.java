package i05;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;

/* loaded from: classes7.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f266035d;

    public l0(m0 m0Var) {
        this.f266035d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f266035d;
        SelectPrivacyContactsFromRangeUI.n7(m0Var.f266037d);
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", x8.c1(m0Var.f266037d.D.f266046r, ","));
        m0Var.f266037d.setResult(-1, intent);
        m0Var.f266037d.finish();
    }
}
