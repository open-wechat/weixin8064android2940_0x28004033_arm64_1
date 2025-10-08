package a94;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f1802d;

    public g(h hVar) {
        this.f1802d = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f1802d.f1803d.finish();
    }
}
