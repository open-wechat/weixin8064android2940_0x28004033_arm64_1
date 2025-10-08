package hf2;

import android.content.Context;

/* loaded from: classes2.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f261106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f261107e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261108f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f261109g;

    public c0(y0 y0Var, Context context, String str, boolean z16) {
        this.f261106d = y0Var;
        this.f261107e = context;
        this.f261108f = str;
        this.f261109g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f261106d.C3(this.f261107e, this.f261108f, this.f261109g, false);
    }
}
