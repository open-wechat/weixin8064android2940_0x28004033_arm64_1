package a12;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;

/* loaded from: classes3.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f469d;

    /* renamed from: e */
    public final /* synthetic */ FavTopTagPanel f470e;

    public j0(View view, FavTopTagPanel favTopTagPanel) {
        this.f469d = view;
        this.f470e = favTopTagPanel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableI = is4.a.i(this.f470e.getContext(), R.drawable.tz);
        View view = this.f469d;
        view.setBackground(drawableI);
        view.invalidate();
    }
}
