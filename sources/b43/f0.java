package b43;

import android.app.Activity;
import android.content.res.Resources;

/* loaded from: classes6.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f11871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f11872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f11873f;

    public f0(Activity activity, String str, String str2) {
        this.f11871d = activity;
        this.f11872e = str;
        this.f11873f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        Activity activity = this.f11871d;
        if (activity.isFinishing()) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(activity);
        g0Var.setTitle(this.f11872e + ": \u68c0\u6d4b\u5230 js \u5f02\u5e38");
        g0Var.s(this.f11873f);
        g0Var.x("\u9a6c\u4e0a\u4fee", true, null);
        g0Var.u("\u4e0d\u518d\u63d0\u9192", true, e0.f11869d);
        g0Var.show();
    }
}
