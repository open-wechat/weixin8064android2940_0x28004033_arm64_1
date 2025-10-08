package a94;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f1799d;

    public c(d dVar) {
        this.f1799d = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f1799d.f1800d.finish();
    }
}
