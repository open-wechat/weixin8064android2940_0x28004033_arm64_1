package wv0;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f417583d;

    public g(Runnable runnable) {
        this.f417583d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Runnable runnable = this.f417583d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
