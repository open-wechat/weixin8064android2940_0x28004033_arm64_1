package y45;

import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f429770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f429771e;

    public a3(b3 b3Var, boolean z16) {
        this.f429771e = b3Var;
        this.f429770d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f429770d;
        Boolean boolValueOf = Boolean.valueOf(z16);
        b3 b3Var = this.f429771e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SwipeBackLayout", "on Complete, result %B, releaseLeft %d", boolValueOf, Integer.valueOf(b3Var.f429777b));
        SwipeBackLayout swipeBackLayout = b3Var.f429779d;
        swipeBackLayout.f198041s = z16;
        if (!z16) {
            swipeBackLayout.f198044v = false;
        } else if (b3Var.f429777b > 0) {
            p2.b(0.0f);
        } else {
            p2.b(1.0f);
        }
        b3Var.f429779d.d(z16);
        if (z16) {
            SwipeBackLayout swipeBackLayout2 = b3Var.f429779d;
            if (swipeBackLayout2.f198045w) {
                int i16 = b3Var.f429777b;
                if (i16 == 0) {
                    com.tencent.mm.ui.tools.f4.a(swipeBackLayout2.f198034i, 200L, 0.0f, 0.0f, new x2(this));
                } else {
                    com.tencent.mm.ui.tools.f4.a(swipeBackLayout2.f198034i, 200L, i16, 0.0f, new z2(this));
                    p2.a(true, b3Var.f429777b, true);
                }
            }
        }
        b3Var.f429779d.f198045w = false;
    }
}
