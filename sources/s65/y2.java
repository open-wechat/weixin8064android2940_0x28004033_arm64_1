package s65;

import android.view.View;
import com.tencent.mm.view.PhotoView;

/* loaded from: classes14.dex */
public class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PhotoView f352720d;

    public y2(PhotoView photoView) {
        this.f352720d = photoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        PhotoView photoView = this.f352720d;
        View.OnClickListener onClickListener = photoView.f200073r;
        if (onClickListener != null) {
            onClickListener.onClick(photoView);
        }
    }
}
