package ge3;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.patmsg.ui.PatPopupWindow;

/* loaded from: classes7.dex */
public class l implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ View f237797d;

    /* renamed from: e */
    public final /* synthetic */ PatPopupWindow f237798e;

    public l(PatPopupWindow patPopupWindow, View view) {
        this.f237798e = patPopupWindow;
        this.f237797d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f237797d.postDelayed(new k(this), 175L);
    }
}
