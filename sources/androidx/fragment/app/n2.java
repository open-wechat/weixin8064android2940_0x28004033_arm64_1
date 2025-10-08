package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes12.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Fragment f7088d;

    /* renamed from: e */
    public final /* synthetic */ Fragment f7089e;

    /* renamed from: f */
    public final /* synthetic */ boolean f7090f;

    /* renamed from: g */
    public final /* synthetic */ t0.b f7091g;

    /* renamed from: h */
    public final /* synthetic */ View f7092h;

    /* renamed from: i */
    public final /* synthetic */ b3 f7093i;

    /* renamed from: m */
    public final /* synthetic */ Rect f7094m;

    public n2(Fragment fragment, Fragment fragment2, boolean z16, t0.b bVar, View view, b3 b3Var, Rect rect) {
        this.f7088d = fragment;
        this.f7089e = fragment2;
        this.f7090f = z16;
        this.f7091g = bVar;
        this.f7092h = view;
        this.f7093i = b3Var;
        this.f7094m = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        r2.c(this.f7088d, this.f7089e, this.f7090f, this.f7091g, false);
        View view = this.f7092h;
        if (view != null) {
            this.f7093i.i(view, this.f7094m);
        }
    }
}
