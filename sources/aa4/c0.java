package aa4;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryTipsPopupWindow;

/* loaded from: classes9.dex */
public class c0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ View f2077d;

    /* renamed from: e */
    public final /* synthetic */ TopStoryTipsPopupWindow f2078e;

    public c0(TopStoryTipsPopupWindow topStoryTipsPopupWindow, View view) {
        this.f2078e = topStoryTipsPopupWindow;
        this.f2077d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f2077d.postDelayed(new b0(this), 175L);
    }
}
