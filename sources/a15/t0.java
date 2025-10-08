package a15;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WindowManager f660d;

    /* renamed from: e */
    public final /* synthetic */ View f661e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(WindowManager windowManager, View view) {
        super(0);
        this.f660d = windowManager;
        this.f661e = view;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            this.f660d.removeView(this.f661e);
        } catch (Exception e16) {
            m2.e(a1.f577r, "removeView, dismiss failed: " + e16.getMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
