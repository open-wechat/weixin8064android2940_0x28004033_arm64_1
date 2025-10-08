package xp4;

import android.graphics.Bitmap;
import android.widget.PopupWindow;

/* loaded from: classes6.dex */
public class u0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f426131d;

    public u0(Bitmap bitmap) {
        this.f426131d = bitmap;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        Bitmap bitmap = this.f426131d;
        if (bitmap != null) {
            bitmap.isRecycled();
        }
    }
}
