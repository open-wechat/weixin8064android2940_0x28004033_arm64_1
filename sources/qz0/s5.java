package qz0;

import android.view.MenuItem;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.VerifyQQUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class s5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final WeakReference f341132d;

    public s5(VerifyQQUI verifyQQUI) {
        this.f341132d = new WeakReference(verifyQQUI);
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        VerifyQQUI verifyQQUI = (VerifyQQUI) this.f341132d.get();
        if (verifyQQUI != null && !verifyQQUI.isFinishing()) {
            EditText editText = (EditText) verifyQQUI.findViewById(R.id.aim);
            EditText editText2 = (EditText) verifyQQUI.findViewById(R.id.ail);
            String strTrim = editText.getText().toString().trim();
            verifyQQUI.f68868h = editText2.getText().toString().trim();
            try {
                long jU = x8.U(strTrim, 0L);
                verifyQQUI.f68867g = jU;
                if (jU < 10000) {
                    tw4.e1.i(verifyQQUI.getContext(), R.string.aie, R.string.aic);
                    return true;
                }
                if (verifyQQUI.f68868h.equals("")) {
                    tw4.e1.i(verifyQQUI.getContext(), R.string.aid, R.string.aic);
                    return true;
                }
                verifyQQUI.hideVKB();
                oz0.b bVar = new oz0.b(verifyQQUI.f68867g, verifyQQUI.f68868h, "", "", "", 1, verifyQQUI.f68872o, verifyQQUI.f68873p, false);
                rg0.j1.d().g(bVar);
                verifyQQUI.f68866f = tw4.e1.P(verifyQQUI.getContext(), verifyQQUI.getString(R.string.aig), verifyQQUI.getString(R.string.ai8), true, true, new r5(this, bVar));
                return true;
            } catch (Exception unused) {
                tw4.e1.i(verifyQQUI.getContext(), R.string.aie, R.string.aic);
            }
        }
        return true;
    }
}
