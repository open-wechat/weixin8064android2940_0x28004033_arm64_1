package rf4;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class j0 {

    /* renamed from: a */
    public int f345045a;

    /* renamed from: b */
    public String f345046b;

    /* renamed from: c */
    public boolean f345047c;

    public static j0 b(int i16, int i17) {
        j0 j0Var = new j0();
        j0Var.f345047c = false;
        j0Var.f345045a = i16;
        j0Var.f345046b = "";
        return j0Var;
    }

    public static j0 c(int i16, String str) {
        j0 j0Var = new j0();
        j0Var.f345047c = true;
        j0Var.f345045a = i16;
        j0Var.f345046b = str;
        return j0Var;
    }

    public void a(Context context, boolean z16) {
        if (!this.f345047c) {
            tw4.e1.E(context, context.getString(R.string.kpu), "", false);
            return;
        }
        if ((context instanceof WalletBaseUI ? w95.t.a((WalletBaseUI) context, null, 1000, this.f345045a, this.f345046b) : false) || x8.K0(this.f345046b)) {
            return;
        }
        if (z16) {
            co.a.makeText(context, this.f345046b, 1).show();
        } else {
            tw4.e1.E(context, this.f345046b, "", false);
        }
    }
}
