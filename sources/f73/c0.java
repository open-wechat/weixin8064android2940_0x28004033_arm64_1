package f73;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderStreamMonitorView f226364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(FinderStreamMonitorView finderStreamMonitorView) {
        super(0);
        this.f226364d = finderStreamMonitorView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f226364d.findViewById(R.id.gsd);
    }
}
