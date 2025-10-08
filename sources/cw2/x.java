package cw2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f206582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f206583e;

    public x(kotlin.jvm.internal.h0 h0Var, Context context) {
        this.f206582d = h0Var;
        this.f206583e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f206583e;
        this.f206582d.f292782d = r3.g(context, context.getResources().getString(R.string.f46576zq), false, 0, w.f206581d);
    }
}
