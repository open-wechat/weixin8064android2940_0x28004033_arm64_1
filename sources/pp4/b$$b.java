package pp4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final /* synthetic */ class b$$b implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.AlarmPermissionHelper", "cancel request schedule exact alarm permission", null);
        u.m("android.permission.SCHEDULE_EXACT_ALARM", 161);
        b.f329708a = false;
    }
}
