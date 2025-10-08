package ls;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.ImageView;
import bv4.n0;
import kotlin.jvm.internal.o;
import o30.w;
import qr.y0;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f299415a = new n();

    public final void a(xn4.h recordDataItem, Bitmap bitmap, ImageView imgView) {
        h30.f fVarIa;
        o.g(recordDataItem, "recordDataItem");
        o.g(imgView, "imgView");
        int i16 = recordDataItem.f329097d;
        if (recordDataItem.getInteger(i16 + 2) == 2 || recordDataItem.getInteger(i16 + 2) == 4) {
            if (recordDataItem.getThumbWidth() == 0 || recordDataItem.getThumbHeight() == 0) {
                fVarIa = ((w) ((y0) n0.c(y0.class))).Ia(bitmap != null ? bitmap.getWidth() : 0, bitmap != null ? bitmap.getHeight() : 0);
            } else {
                fVarIa = ((w) ((y0) n0.c(y0.class))).Ia(recordDataItem.getThumbWidth(), recordDataItem.getThumbHeight());
            }
            ViewGroup.LayoutParams layoutParams = imgView.getLayoutParams();
            layoutParams.width = fVarIa.f258634a;
            layoutParams.height = fVarIa.f258635b;
            imgView.setLayoutParams(layoutParams);
        }
    }
}
