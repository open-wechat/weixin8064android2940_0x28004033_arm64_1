package f03;

import android.view.View;

/* loaded from: classes12.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f224898d;

    /* renamed from: e */
    public final /* synthetic */ int f224899e;

    /* renamed from: f */
    public final /* synthetic */ u0 f224900f;

    public t0(u0 u0Var, View view, int i16) {
        this.f224900f = u0Var;
        this.f224898d = view;
        this.f224899e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f224900f.a(this.f224898d, this.f224899e);
    }
}
