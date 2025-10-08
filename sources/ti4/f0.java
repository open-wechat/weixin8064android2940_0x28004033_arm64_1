package ti4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.m3;
import tb0.r0;
import tw4.g3;

/* loaded from: classes.dex */
public final class f0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g3 f364813a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364814b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r0 f364815c;

    public f0(g3 g3Var, kotlin.jvm.internal.c0 c0Var, r0 r0Var) {
        this.f364813a = g3Var;
        this.f364814b = c0Var;
        this.f364815c = r0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        g3 g3Var = this.f364813a;
        if (g3Var.T || this.f364814b.f292771d) {
            return;
        }
        r4.H(a3.e()).putBoolean("tophitory_show_comment_dialog", false);
        r0 r0Var = this.f364815c;
        if (r0Var != null) {
            r0Var.a(g3Var.T);
        }
    }
}
