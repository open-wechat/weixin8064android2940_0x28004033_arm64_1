package xp4;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f425897d;

    public b(a aVar) {
        this.f425897d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a aVar = this.f425897d;
        aVar.f(false, false, aVar.f425873r, aVar.f425880y);
    }
}
