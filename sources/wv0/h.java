package wv0;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class h implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f417584d;

    public h(Runnable runnable) {
        this.f417584d = runnable;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        Runnable runnable = this.f417584d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
