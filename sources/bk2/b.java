package bk2;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import md2.k4;

/* loaded from: classes3.dex */
public final class b extends com.tencent.mm.plugin.finder.live.plugin.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        if (((dk2.j) P0(dk2.j.class)).f212135x) {
            K0(8);
        } else {
            k4.f304092a.f(this, false);
            root.post(new a(this, root));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(int i16) {
        if (((dk2.j) P0(dk2.j.class)).f212135x) {
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = i16 + nk.c(a3.f181960a);
        viewGroup.setLayoutParams(layoutParams2);
        viewGroup.setVisibility(0);
    }
}
