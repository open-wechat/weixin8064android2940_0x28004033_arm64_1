package v74;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class v implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f380075d;

    public v(DialogInterface.OnCancelListener onCancelListener) {
        this.f380075d = onCancelListener;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.j("MicroMsg.TingMembershipHelper", "showTipsDialog cancel", null);
        DialogInterface.OnCancelListener onCancelListener = this.f380075d;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
