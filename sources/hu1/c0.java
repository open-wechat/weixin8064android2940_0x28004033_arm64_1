package hu1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes10.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f265195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f265196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f265197f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f265198g;

    public c0(c4 c4Var, boolean z16, Context context, h0 h0Var) {
        this.f265195d = c4Var;
        this.f265196e = z16;
        this.f265197f = context;
        this.f265198g = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f265195d.dismiss();
        if (this.f265196e) {
            h0 h0Var = this.f265198g;
            su1.i.c(this.f265197f, 6, h0Var.f265211i.getMd5(), h0Var.f383255e);
        }
    }
}
