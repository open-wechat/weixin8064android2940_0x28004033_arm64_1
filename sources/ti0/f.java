package ti0;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.rtmp.ui.TXCloudVideoView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f extends RoundCornerRelativeLayout {

    /* renamed from: f, reason: collision with root package name */
    public final TXCloudVideoView f364678f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context);
        o.g(context, "context");
        TXCloudVideoView tXCloudVideoView = new TXCloudVideoView(context);
        this.f364678f = tXCloudVideoView;
        addView(tXCloudVideoView, new ViewGroup.LayoutParams(-1, -1));
    }

    public final TXCloudVideoView getVideoView() {
        return this.f364678f;
    }
}
