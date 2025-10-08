package hr0;

import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import xq0.w4;
import xq0.x4;

/* loaded from: classes6.dex */
public final class k0 extends xq0.a {

    /* renamed from: g, reason: collision with root package name */
    public h0 f264459g;

    /* renamed from: h, reason: collision with root package name */
    public SelectorView f264460h;

    /* renamed from: i, reason: collision with root package name */
    public volatile CountDownTimer f264461i;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f264462m;

    /* renamed from: n, reason: collision with root package name */
    public g0 f264463n;

    /* JADX WARN: Illegal instructions before constructor call */
    public k0(ViewGroup sideToolbar, ViewGroup rootView) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = sideToolbar.findViewById(R.id.re7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264459g = h0.f264450d;
        this.f426200d.setOnClickListener(new f0(this, sideToolbar, rootView));
    }

    public final boolean b() {
        this.f264462m = true;
        CountDownTimer countDownTimer = this.f264461i;
        if (countDownTimer == null) {
            return false;
        }
        countDownTimer.cancel();
        this.f264461i = null;
        g0 g0Var = this.f264463n;
        if (g0Var != null) {
            x4 x4Var = (x4) g0Var;
            int i16 = ShootComposingPluginLayout.T1;
            ShootComposingPluginLayout shootComposingPluginLayout = x4Var.f426820c;
            kotlinx.coroutines.l.d(shootComposingPluginLayout.getScope(), null, null, new w4(shootComposingPluginLayout, null), 3, null);
            s0 flashControlPlugin = shootComposingPluginLayout.getFlashControlPlugin();
            if (flashControlPlugin.f264497m == m0.f264469d) {
                ((ShootComposingPluginLayout) flashControlPlugin.f264495h).d1(false);
            }
            shootComposingPluginLayout.getRootView().removeView(x4Var.f426819b);
            shootComposingPluginLayout.getRecordPlugin().b(false);
            shootComposingPluginLayout.O0();
            shootComposingPluginLayout.getFavoritePlugin().c();
            shootComposingPluginLayout.getRecordPlugin().reset();
            shootComposingPluginLayout.getRecordPlugin().b(true);
        }
        return true;
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        if (this.f264461i != null) {
            b();
            return true;
        }
        SelectorView selectorView = this.f264460h;
        if (selectorView != null) {
            return selectorView.a();
        }
        return false;
    }
}
