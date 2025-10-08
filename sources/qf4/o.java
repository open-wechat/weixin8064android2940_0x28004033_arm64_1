package qf4;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f336546e;

    public o(boolean z16, Activity activity) {
        this.f336545d = z16;
        this.f336546e = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (this.f336545d) {
            this.f336546e.finish();
        }
    }
}
