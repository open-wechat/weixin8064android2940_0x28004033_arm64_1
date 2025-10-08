package fu4;

import com.tencent.mm.ui.widget.dialog.e2;
import kotlin.jvm.internal.c0;

/* loaded from: classes6.dex */
public final class s implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f233724a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f233725b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f233726c;

    public s(c0 c0Var, di5.l lVar, c0 c0Var2) {
        this.f233724a = c0Var;
        this.f233725b = lVar;
        this.f233726c = c0Var2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        if (this.f233724a.f292771d) {
            return;
        }
        this.f233725b.invoke(Boolean.valueOf(this.f233726c.f292771d));
    }
}
