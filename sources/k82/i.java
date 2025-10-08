package k82;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ j f287169d;

    public i(j jVar) {
        this.f287169d = jVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        m2.j("GiftActivityJumpToastWidget", "dismiss half dialog", null);
        this.f287169d.f287182g = null;
    }
}
