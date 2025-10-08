package qf4;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class b implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336512e;

    public b(boolean z16, Activity activity) {
        this.f336511d = z16;
        this.f336512e = activity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f336511d) {
            this.f336512e.finish();
        }
    }
}
