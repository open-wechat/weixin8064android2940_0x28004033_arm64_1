package k83;

import android.widget.TextView;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;

/* loaded from: classes13.dex */
public final class e5 implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultitalkFrameView f287373d;

    public e5(MultitalkFrameView multitalkFrameView) {
        this.f287373d = multitalkFrameView;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "refreshDebugInfo";
    }

    @Override // java.lang.Runnable
    public void run() {
        MultitalkFrameView multitalkFrameView = this.f287373d;
        TextView textView = multitalkFrameView.f141531f;
        if (textView != null) {
            textView.setText(wk5.b0.b("\n            mid: " + multitalkFrameView.mId + "\n            fps: " + multitalkFrameView.f141540r + "\n            size: " + multitalkFrameView.f141543u + 'x' + multitalkFrameView.f141544v + "\n            isILink: " + multitalkFrameView.f141542t + "\n            "));
        }
        multitalkFrameView.f141540r = 0;
    }
}
