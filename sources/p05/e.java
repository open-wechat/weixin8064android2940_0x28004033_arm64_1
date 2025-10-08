package p05;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class e implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f323593d;

    public e(g gVar) {
        this.f323593d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f323593d.f323598f = true;
    }
}
