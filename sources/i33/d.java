package i33;

import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes.dex */
public final class d implements y0 {

    /* renamed from: d */
    public final /* synthetic */ e f266604d;

    public d(e eVar) {
        this.f266604d = eVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        e eVar = this.f266604d;
        eVar.r().invoke(eVar.h(1, "cancel"));
    }
}
