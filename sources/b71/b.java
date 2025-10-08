package b71;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Runnable f12842d;

    public b(d dVar, Runnable runnable) {
        this.f12842d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f12842d.run();
    }
}
