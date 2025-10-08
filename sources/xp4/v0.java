package xp4;

import android.content.DialogInterface;
import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class v0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f426163d;

    public v0(Bitmap bitmap) {
        this.f426163d = bitmap;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Bitmap bitmap = this.f426163d;
        if (bitmap != null) {
            bitmap.isRecycled();
        }
    }
}
