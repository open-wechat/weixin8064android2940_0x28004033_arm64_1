package u72;

import com.tencent.mm.ui.widget.dialog.y0;
import kotlin.jvm.internal.c0;

/* loaded from: classes2.dex */
public final class k implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f370739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f370740e;

    public k(m mVar, c0 c0Var) {
        this.f370739d = mVar;
        this.f370740e = c0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        di5.l lVar = this.f370739d.f370747e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(this.f370740e.f292771d));
        }
    }
}
