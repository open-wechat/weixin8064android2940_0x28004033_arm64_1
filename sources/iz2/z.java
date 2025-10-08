package iz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegRebindUI;
import rg0.j1;

/* loaded from: classes12.dex */
public final class z implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gz2.h f275232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KidsWatchRegRebindUI f275233e;

    public z(gz2.h hVar, KidsWatchRegRebindUI kidsWatchRegRebindUI) {
        this.f275232d = hVar;
        this.f275233e = kidsWatchRegRebindUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f275232d);
        j1.d().s(5888, this.f275233e);
    }
}
