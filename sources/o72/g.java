package o72;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes.dex */
public final class g implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f317077d;

    public g(q qVar) {
        this.f317077d = qVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m2.e("FinderLiveScreenShotShareEntranceController", "#onEntranceClick cancel dialog by user", null);
        q2 q2Var = this.f317077d.f317106s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }
}
