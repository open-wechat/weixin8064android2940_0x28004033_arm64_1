package r83;

import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f343350d;

    public a(Context context) {
        this.f343350d = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        c.j(this.f343350d, "dlg");
        d.c(c.i(), 0, 0, 0, 0, 0, 0, 0, 0, null, 1);
    }
}
