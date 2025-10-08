package gh4;

import android.content.pm.PackageManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import javax.crypto.NoSuchPaddingException;
import wq4.ew6;

/* loaded from: classes8.dex */
public class i extends c {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f247219d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f247220e;

    public i(boolean z16) {
        this.f247220e = z16;
    }

    @Override // gh4.d
    public String b() {
        return "WearCancelNotificationTask";
    }

    @Override // gh4.c
    public void c() throws NoSuchPaddingException, NoSuchAlgorithmException, PackageManager.NameNotFoundException, InvalidKeyException {
        ArrayList arrayList = this.f247219d;
        m2.j("MicroMsg.WearCancelNotificationTask", "Id List=%s", arrayList);
        ew6 ew6Var = new ew6();
        if (arrayList != null) {
            ew6Var.f398561d.addAll(arrayList);
        }
        ew6Var.f398562e = this.f247220e;
        try {
            com.tencent.mm.plugin.wear.model.g.sa().b(20004, ew6Var.toByteArray(), false);
        } catch (IOException unused) {
        }
    }

    public i(ArrayList arrayList) {
        this.f247219d = arrayList;
        this.f247220e = false;
    }
}
