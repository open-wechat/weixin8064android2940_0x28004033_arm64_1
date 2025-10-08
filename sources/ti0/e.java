package ti0;

import android.content.Context;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import kotlin.jvm.internal.o;
import qh0.g;
import v52.g5;

/* loaded from: classes3.dex */
public final class e extends RoundCornerRelativeLayout {

    /* renamed from: f */
    public TextureView f364676f;

    /* renamed from: g */
    public final int f364677g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        o.g(context, "context");
        TextureView textureView = new TextureView(context);
        this.f364676f = textureView;
        this.f364677g = -1;
        addView(textureView, new ViewGroup.LayoutParams(-1, -1));
        int iHashCode = this.f364676f.hashCode();
        this.f364677g = iHashCode;
        m2.j("TRTCVideoRatioLayout", "init add cameraView:" + iHashCode, null);
    }

    public final void d(boolean z16) {
        removeView(this.f364676f);
        if (this.f364676f.getParent() == null) {
            if (z16) {
                removeAllViews();
            }
            addView(this.f364676f, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        m2.e("TRTCVideoRatioLayout", "refreshView fail,camera view have attach to " + this.f364676f.getParent(), null);
        g gVar = g.f336979a;
        sh0.g gVar2 = g.f336980b;
        if (gVar2 != null) {
            ((g5) gVar2).aa("liveAnchorRefreshCameraFail", false);
        }
    }

    public final TextureView getCameraView() {
        return this.f364676f;
    }

    public final void setCameraView(TextureView cameraView) {
        o.g(cameraView, "cameraView");
        if (cameraView.getParent() != null) {
            ViewParent parent = cameraView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(cameraView);
            }
        }
        addView(cameraView, new ViewGroup.LayoutParams(-1, -1));
        this.f364676f = cameraView;
        m2.j("TRTCVideoRatioLayout", "setCameraView cameraView:" + cameraView.hashCode(), null);
        if (cameraView.hashCode() != this.f364677g) {
            g gVar = g.f336979a;
            sh0.g gVar2 = g.f336980b;
            if (gVar2 != null) {
                ((g5) gVar2).aa("liveSetAnchorCameraError", false);
            }
        }
    }
}
