package f73;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes14.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f226446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar) {
        super(0);
        this.f226446d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderStreamMonitorView) ((View) ((oh5.n) this.f226446d.f226455d).getValue()).findViewById(R.id.o39);
    }
}
