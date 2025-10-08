package o35;

import android.view.View;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes6.dex */
public final class t implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f316427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f316428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f316429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q3 f316430g;

    public t(View view, c0 c0Var, h0 h0Var, q3 q3Var) {
        this.f316427d = view;
        this.f316428e = c0Var;
        this.f316429f = h0Var;
        this.f316430g = q3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f316427d.removeOnAttachStateChangeListener(this);
        this.f316428e.f292771d = true;
        Runnable runnable = (Runnable) this.f316429f.f292782d;
        if (runnable != null) {
            this.f316430g.removeCallbacks(runnable);
        }
    }
}
