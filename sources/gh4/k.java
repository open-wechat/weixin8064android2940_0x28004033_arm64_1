package gh4;

import android.content.pm.PackageManager;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import wq4.jw6;

/* loaded from: classes10.dex */
public class k extends c {

    /* renamed from: d, reason: collision with root package name */
    public final int f247224d;

    /* renamed from: e, reason: collision with root package name */
    public final String f247225e;

    public k(int i16, String str) {
        this.f247224d = i16;
        this.f247225e = str;
    }

    @Override // gh4.d
    public String b() {
        return "WearPushPayResponseTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        jw6 jw6Var = new jw6();
        int i16 = this.f247224d;
        if (i16 != 0) {
            switch (i16) {
                case 6:
                    jw6Var.f402732d = 196610;
                    break;
                case 7:
                    jw6Var.f402732d = 196615;
                    break;
                case 8:
                    jw6Var.f402732d = 196614;
                    break;
                case 9:
                    jw6Var.f402732d = 196613;
                    break;
            }
        } else {
            jw6Var.f402732d = 0;
        }
        jw6Var.f402733e = this.f247225e;
        try {
            com.tencent.mm.plugin.wear.model.g.sa().b(20016, jw6Var.toByteArray(), true);
        } catch (IOException unused) {
        }
    }
}
