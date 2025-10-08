package i52;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;

/* loaded from: classes2.dex */
public final class r implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f267108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f267109e;

    public r(FinderEmojiView finderEmojiView, ImageView imageView) {
        this.f267108d = finderEmojiView;
        this.f267109e = imageView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        FinderEmojiView finderEmojiView = this.f267108d;
        ViewTreeObserver viewTreeObserver = finderEmojiView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        ImageView imageView = this.f267109e;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = finderEmojiView.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.width = finderEmojiView.getMeasuredWidth();
    }
}
