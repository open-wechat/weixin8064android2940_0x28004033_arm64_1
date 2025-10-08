package qk3;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeImageView f337765d;

    public c(WeImageView weImageView) {
        this.f337765d = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        Rect rect = new Rect();
        int dimensionPixelOffset = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        WeImageView weImageView = this.f337765d;
        weImageView.getHitRect(rect);
        int i16 = -dimensionPixelOffset;
        rect.inset(i16, i16);
        Object parent = weImageView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return;
        }
        view.setTouchDelegate(new TouchDelegate(rect, weImageView));
    }
}
