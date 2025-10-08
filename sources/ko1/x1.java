package ko1;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;

/* loaded from: classes.dex */
public final class x1 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292541d;

    public x1(CleanCacheUI cleanCacheUI) {
        this.f292541d = cleanCacheUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ((p7) hp3.g.b()).d(new Intent().putExtra("Intro_Need_Clear_Top ", true), this.f292541d.getContext());
    }
}
