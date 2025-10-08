package gh4;

import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.wear.model.a0;
import com.tencent.mm.plugin.wear.model.b0;
import com.tencent.mm.sdk.platformtools.a3;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import rt.c0;
import wq4.rv6;
import wq4.sv6;

/* loaded from: classes8.dex */
public class f extends c {

    /* renamed from: d, reason: collision with root package name */
    public final String f247211d;

    /* renamed from: e, reason: collision with root package name */
    public final String f247212e;

    /* renamed from: f, reason: collision with root package name */
    public final int f247213f;

    public f(String str, String str2, int i16) {
        this.f247211d = str;
        this.f247212e = str2;
        this.f247213f = i16;
    }

    @Override // gh4.d
    public String b() {
        return "WearFriendCreateTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        b0 b0VarMa = com.tencent.mm.plugin.wear.model.g.ma();
        String str = this.f247211d;
        a0 a0VarA = b0VarMa.a(str);
        sv6 sv6Var = new sv6();
        if (this.f247213f == 1) {
            rv6 rv6Var = new rv6();
            rv6Var.f409354d = a0VarA.f171374b;
            rv6Var.f409355e = str;
            rv6Var.f409356f = this.f247212e;
            rv6Var.f409357g = a3.f181960a.getString(R.string.hbd);
            ((w) ((c0) n0.c(c0.class))).getClass();
            Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
            if (bitmapA != null) {
                rv6Var.f409358h = new com.tencent.mm.protobuf.g(com.tencent.mm.plugin.wear.model.c0.a(bitmapA));
            }
            sv6Var.f410238d.add(rv6Var);
        }
        try {
            com.tencent.mm.plugin.wear.model.g.sa().b(20006, sv6Var.toByteArray(), true);
        } catch (IOException unused) {
        }
    }
}
