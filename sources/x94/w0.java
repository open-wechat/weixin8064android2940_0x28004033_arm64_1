package x94;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class w0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f421755d;

    public w0(boolean[] zArr) {
        this.f421755d = zArr;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f421755d[0] = true;
    }
}
