package qf4;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class f implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336522e;

    public f(boolean z16, Activity activity) {
        this.f336521d = z16;
        this.f336522e = activity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f336521d) {
            this.f336522e.finish();
        }
    }
}
