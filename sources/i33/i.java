package i33;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public static final i f266608d = new i();

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        m2.j("MBJsApiShowModal", "dismiss", null);
    }
}
