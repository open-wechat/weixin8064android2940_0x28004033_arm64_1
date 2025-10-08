package b32;

/* loaded from: classes.dex */
public final class p implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f11592d;

    public p(di5.l lVar) {
        this.f11592d = lVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        di5.l lVar = this.f11592d;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
    }
}
