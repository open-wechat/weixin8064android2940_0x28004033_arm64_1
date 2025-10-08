package f73;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes6.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderStreamMonitorView f226452d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FinderStreamMonitorView finderStreamMonitorView) {
        super(0);
        this.f226452d = finderStreamMonitorView;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f226452d.findViewById(R.id.l38);
    }
}
