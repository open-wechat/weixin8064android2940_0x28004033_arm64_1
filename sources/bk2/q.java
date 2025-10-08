package bk2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.vd;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.plugin.finder.live.plugin.e {

    /* renamed from: p, reason: collision with root package name */
    public final String f16767p;

    /* renamed from: q, reason: collision with root package name */
    public vd f16768q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f16769r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16767p = "ReplayExceptionLazyPlugin";
    }

    @Override // aj0.a
    public boolean B0() {
        ViewGroup viewGroup = this.f16769r;
        if (!(viewGroup != null && viewGroup.getVisibility() == 0)) {
            return false;
        }
        R0().finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public boolean H0() {
        ViewGroup viewGroup = this.f16769r;
        if (!(viewGroup != null && viewGroup.getVisibility() == 0)) {
            return false;
        }
        R0().finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(String str) {
        if (this.f16768q == null) {
            ViewGroup viewGroup = this.f3734d;
            viewGroup.removeAllViews();
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.aq5, viewGroup, true);
            viewInflate.setOnClickListener(l.f16733d);
            ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.fg8);
            if (viewGroup2 != null) {
                this.f16769r = viewGroup2;
                viewGroup2.setBackgroundColor(viewGroup2.getContext().getResources().getColor(R.color.f35355w, null));
                this.f16768q = new vd(viewGroup2, str, ((zd2.v0) S0().a(zd2.v0.class)).h4(), null, 8, null);
            }
        }
    }
}
