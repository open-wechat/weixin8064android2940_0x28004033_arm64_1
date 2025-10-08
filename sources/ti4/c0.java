package ti4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.m3;
import tb0.r0;

/* loaded from: classes.dex */
public final class c0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364795a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364796b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f364797c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f364798d;

    public c0(kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, String str, r0 r0Var) {
        this.f364795a = c0Var;
        this.f364796b = c0Var2;
        this.f364797c = str;
        this.f364798d = r0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        kotlin.jvm.internal.c0 c0Var = this.f364795a;
        if (c0Var.f292771d || this.f364796b.f292771d) {
            return;
        }
        r4.H(a3.e()).putBoolean(this.f364797c, false);
        r0 r0Var = this.f364798d;
        if (r0Var != null) {
            r0Var.a(c0Var.f292771d);
        }
    }
}
