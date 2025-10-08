package gh4;

import android.content.pm.PackageManager;
import com.tencent.mm.plugin.wear.model.c0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import wq4.ww6;

/* loaded from: classes8.dex */
public class l extends c {

    /* renamed from: d, reason: collision with root package name */
    public final int f247226d;

    /* renamed from: e, reason: collision with root package name */
    public final String f247227e;

    public l(int i16, String str) {
        this.f247226d = i16;
        this.f247227e = str;
    }

    @Override // gh4.d
    public String b() {
        return "WearVoipControllerTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException, IOException {
        String str = this.f247227e;
        int i16 = this.f247226d;
        switch (i16) {
            case 20010:
                ww6 ww6Var = new ww6();
                ww6Var.f413797d = str;
                ww6Var.f413798e = c0.b(str);
                com.tencent.mm.plugin.wear.model.g.sa().b(i16, ww6Var.toByteArray(), false);
                break;
            case 20011:
            case 20012:
                try {
                    com.tencent.mm.plugin.wear.model.g.sa().b(i16, str.getBytes("utf8"), false);
                    break;
                } catch (UnsupportedEncodingException | IOException unused) {
                    return;
                }
        }
    }
}
