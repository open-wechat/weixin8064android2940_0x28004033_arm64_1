package it2;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.GalleryPickerFragment;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends m2 {

    /* renamed from: d */
    public final Paint f272375d;

    /* renamed from: e */
    public final /* synthetic */ GalleryPickerFragment f272376e;

    public a(GalleryPickerFragment galleryPickerFragment) throws Resources.NotFoundException {
        this.f272376e = galleryPickerFragment;
        int color = a3.f181960a.getResources().getColor(R.color.aaq);
        Paint paint = new Paint();
        this.f272375d = paint;
        paint.setColor(color);
        paint.setStrokeWidth(6.4f);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iU0 = parent.u0(view);
        if (iU0 % 4 == 0) {
            outRect.left = 4;
        }
        outRect.right = 4;
        outRect.bottom = 4;
        boolean z16 = false;
        if (iU0 >= 0 && iU0 < 4) {
            z16 = true;
        }
        if (z16) {
            outRect.top = 4;
        }
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        o.g(c16, "c");
        o.g(parent, "parent");
        o.g(state, "state");
        this.f272376e.getClass();
        h3 h3VarO0 = parent.o0(0);
        View view = h3VarO0 != null ? h3VarO0.itemView : null;
        if (view != null) {
            c16.drawRect(new Rect(view.getLeft() + 2, view.getTop() + 2, view.getRight() - 2, view.getBottom() - 2), this.f272375d);
        }
    }
}
