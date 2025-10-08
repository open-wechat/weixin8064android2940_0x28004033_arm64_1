package m83;

import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;

/* loaded from: classes13.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkSmallControlIconLayout f303434d;

    public g0(MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout) {
        this.f303434d = multiTalkSmallControlIconLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e3.sa().R(this.f303434d.isChceked);
    }
}
