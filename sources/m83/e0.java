package m83;

import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.MultiTalkSmallControlIconLayout;

/* loaded from: classes13.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkSmallControlIconLayout f303414d;

    public e0(MultiTalkSmallControlIconLayout multiTalkSmallControlIconLayout) {
        this.f303414d = multiTalkSmallControlIconLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e3.sa().Q(this.f303414d.isChceked);
    }
}
