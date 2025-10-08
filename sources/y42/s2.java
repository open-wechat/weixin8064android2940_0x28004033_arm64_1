package y42;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class s2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f429704d;

    public s2(di5.a aVar) {
        this.f429704d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        di5.a aVar = this.f429704d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
