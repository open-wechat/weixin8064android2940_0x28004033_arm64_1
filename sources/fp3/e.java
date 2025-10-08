package fp3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class e implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f232611d;

    public e(f fVar) {
        this.f232611d = fVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f232611d.f232621m = false;
    }
}
