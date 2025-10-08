package kc1;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f288337d;

    public e(Activity activity) {
        this.f288337d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        b bVar = f.f288339b;
        if (bVar != null) {
            ((g) bVar).a(this.f288337d, 2);
        }
    }
}
