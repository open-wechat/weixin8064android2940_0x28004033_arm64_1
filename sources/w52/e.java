package w52;

import com.tencent.mm.ui.widget.dialog.e2;

/* loaded from: classes.dex */
public final class e implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f389035a;

    public e(g gVar) {
        this.f389035a = gVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        di5.a aVar = this.f389035a.f389058s;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
