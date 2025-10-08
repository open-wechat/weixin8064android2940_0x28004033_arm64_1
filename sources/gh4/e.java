package gh4;

import android.content.pm.PackageManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import nt0.w1;
import r53.i3;
import rg0.j1;
import wq4.ov6;

/* loaded from: classes8.dex */
public class e extends c {
    @Override // gh4.d
    public String b() {
        return "WearFailMsgCreateTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        int size = ((u1) ((i3) j1.s(i3.class))).Ka().c2().size();
        ov6 ov6Var = new ov6();
        ov6Var.f406844d = com.tencent.mm.plugin.wear.model.g.ma().a(w1.s()).f171374b;
        ov6Var.f406845e = a3.f181960a.getString(R.string.f46466wp);
        ov6Var.f406846f = a3.f181960a.getString(R.string.hac, Integer.valueOf(size));
        try {
            com.tencent.mm.plugin.wear.model.g.sa().b(20005, ov6Var.toByteArray(), true);
        } catch (IOException unused) {
        }
    }
}
