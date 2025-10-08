package rv2;

import android.app.Activity;
import android.content.res.Resources;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f350016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f350017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1 f350018f;

    public x1(y1 y1Var, LinkedList linkedList, boolean z16) {
        this.f350018f = y1Var;
        this.f350016d = linkedList;
        this.f350017e = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        y1 y1Var = this.f350018f;
        if (((Activity) y1Var.f350023a.getContext()).isFinishing() || ((Activity) y1Var.f350023a.getContext()).isDestroyed()) {
            return;
        }
        y1Var.f350023a.g(this.f350016d, this.f350017e, false);
        y1Var.f350023a.f349753w = true;
    }
}
