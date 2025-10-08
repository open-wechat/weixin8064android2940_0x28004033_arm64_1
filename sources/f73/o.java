package f73;

import android.view.View;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f226466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226467e;

    public o(View view, FinderStreamMonitorView finderStreamMonitorView) {
        this.f226466d = view;
        this.f226467e = finderStreamMonitorView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f226466d.setTranslationX(-this.f226467e.getTranslateOffset());
    }
}
