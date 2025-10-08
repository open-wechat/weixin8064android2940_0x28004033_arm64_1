package uc4;

import com.tencent.mm.plugin.vlog.ui.widget.VLogThumbView;

/* loaded from: classes10.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VLogThumbView f372140d;

    public q(VLogThumbView vLogThumbView) {
        this.f372140d = vLogThumbView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cc4.r rVar = this.f372140d.f166078g;
        rVar.notifyItemRangeChanged(0, rVar.getItemCount());
    }
}
