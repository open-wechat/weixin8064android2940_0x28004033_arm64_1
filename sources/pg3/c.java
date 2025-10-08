package pg3;

import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileServiceInfoDrawer f327101d;

    public c(BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer) {
        this.f327101d = bizProfileServiceInfoDrawer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = BizProfileServiceInfoDrawer.f145487z;
        this.f327101d.r(true, true, 0);
    }
}
