package xp4;

import android.content.DialogInterface;
import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class w0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f426166d;

    public w0(Bitmap bitmap) {
        this.f426166d = bitmap;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Bitmap bitmap = this.f426166d;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMConfirmDialog", "bitmap recycle %s", bitmap.toString());
        bitmap.recycle();
    }
}
