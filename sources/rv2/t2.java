package rv2;

import android.app.Activity;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f349972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f349973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f349974f;

    public t2(u2 u2Var, LinkedList linkedList, boolean z16) {
        this.f349974f = u2Var;
        this.f349972d = linkedList;
        this.f349973e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 u2Var = this.f349974f;
        if (((Activity) u2Var.f349979a.getContext()).isFinishing() || ((Activity) u2Var.f349979a.getContext()).isDestroyed()) {
            return;
        }
        u2Var.f349979a.postDelayed(new s2(this), 100L);
        u2Var.f349979a.c(this.f349972d, this.f349973e, false);
    }
}
