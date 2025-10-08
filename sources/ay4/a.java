package ay4;

import android.view.ViewTreeObserver;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.gallery.view.FullScreenStatusMaskView;

/* loaded from: classes3.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ FullScreenStatusMaskView f10358d;

    public a(FullScreenStatusMaskView fullScreenStatusMaskView) {
        this.f10358d = fullScreenStatusMaskView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        FullScreenStatusMaskView fullScreenStatusMaskView = this.f10358d;
        if (fullScreenStatusMaskView.f189447e.getLineCount() > 1) {
            fullScreenStatusMaskView.f189447e.setTextSize(0, is4.a.h(fullScreenStatusMaskView.getContext(), R.dimen.b3));
        }
        fullScreenStatusMaskView.f189447e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
