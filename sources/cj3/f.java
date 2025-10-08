package cj3;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public r3 f24208a;

    /* renamed from: b, reason: collision with root package name */
    public di5.a f24209b = d.f24206d;

    public final void a() {
        r3 r3Var = this.f24208a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f24208a = null;
    }

    public final void b(Context context, boolean z16, int i16, di5.a cancel) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(cancel, "cancel");
        this.f24209b = cancel;
        if (this.f24208a == null) {
            this.f24208a = r3.g(context, context.getString(i16), z16, 0, new e(this));
        }
    }
}
