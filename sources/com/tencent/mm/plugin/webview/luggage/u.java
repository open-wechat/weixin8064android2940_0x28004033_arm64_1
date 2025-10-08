package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.repairer.config.multitask.RepairerConfigSwipeToMultiTask;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import me.imid.swipebacklayout.lib.SwipeBackLayout;

/* loaded from: classes6.dex */
public class u implements wh1.w {

    /* renamed from: d, reason: collision with root package name */
    public final e0 f172591d;

    /* renamed from: e, reason: collision with root package name */
    public final Intent f172592e;

    public u(e0 e0Var) {
        Intent intent = new Intent();
        this.f172592e = intent;
        this.f172591d = e0Var;
        intent.putExtras(e0Var.f443453n);
    }

    @Override // wh1.w
    public ViewGroup a() {
        return d() ? (ViewGroup) getActivity().getWindow().getDecorView() : (ViewGroup) this.f172591d.f443450h.getParent();
    }

    @Override // wh1.w
    public int b() {
        return d() ? -1 : 0;
    }

    @Override // wh1.w
    public boolean c() {
        return true;
    }

    public final boolean d() {
        StringBuilder sb6 = new StringBuilder("useActivityEnv: ");
        e0 e0Var = this.f172591d;
        sb6.append(((zc.u) e0Var.f443408f).f443449a.f443459d.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageFloatBallPageAdapter", sb6.toString(), null);
        return ((zc.u) e0Var.f443408f).f443449a.f443459d.size() <= 1;
    }

    @Override // wh1.w
    public boolean f() {
        return false;
    }

    @Override // wh1.w
    public void g(wh1.u uVar) {
    }

    @Override // wh1.w
    public Activity getActivity() {
        return (Activity) this.f172591d.f443406d;
    }

    @Override // wh1.w
    public Bitmap getBitmap() {
        return r35.g.c(getContentView());
    }

    @Override // wh1.w
    public View getContentView() {
        if (!d()) {
            return ((SwipeBackLayout) this.f172591d.f443450h).getTargetView();
        }
        if (((MMActivity) getActivity()).getSwipeBackLayout() != null) {
            return ((MMActivity) getActivity()).getSwipeBackLayout().getTargetContentView();
        }
        return null;
    }

    @Override // wh1.w
    public Intent getIntent() {
        e0 e0Var = this.f172591d;
        boolean zK0 = x8.K0(e0Var.t());
        Intent intent = this.f172592e;
        if (!zK0) {
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, e0Var.t());
        }
        return intent;
    }

    @Override // wh1.w
    public View getMaskView() {
        return getContentView();
    }

    @Override // wh1.w
    public void h(wh1.v vVar) {
        if (d()) {
            tw4.f.c(getActivity(), new t(this, vVar));
        } else {
            ((com.tencent.mm.plugin.ball.ui.z) vVar).a(true);
        }
    }

    @Override // wh1.w
    public boolean i() {
        return false;
    }

    @Override // wh1.w
    public boolean j() {
        return false;
    }

    @Override // wh1.w
    public boolean k() {
        return false;
    }

    @Override // wh1.w
    public void l(int i16) {
    }

    @Override // wh1.w
    public Bitmap n() {
        return null;
    }

    @Override // wh1.w
    public int o() {
        if (a() != null) {
            return a().getHeight();
        }
        return 0;
    }

    @Override // wh1.w
    public boolean p() {
        return false;
    }

    @Override // wh1.w
    public void q(boolean z16) {
        e0 e0Var = this.f172591d;
        if (((zc.u) e0Var.f443408f).f443449a.f(false)) {
            return;
        }
        Activity activity = (Activity) e0Var.f443406d;
        if (z16) {
            activity.getIntent().putExtra("MMActivity.OverrideExitAnimation", R.anim.f34695d6);
            activity.getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34573p);
        } else {
            activity.getIntent().putExtra("MMActivity.OverrideExitAnimation", 0);
            activity.getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
        }
        activity.finish();
    }

    @Override // wh1.w
    public boolean r() {
        return true;
    }

    @Override // wh1.w
    public View s() {
        return null;
    }

    @Override // wh1.w
    public boolean t() {
        ((vt.p0) ((wt.k0) bv4.n0.c(wt.k0.class))).getClass();
        return (qy1.d.g().c(new RepairerConfigSwipeToMultiTask()) == 0) && this.f172591d.f443450h != null;
    }

    @Override // wh1.w
    public View u() {
        return null;
    }

    @Override // wh1.w
    public int v() {
        if (a() != null) {
            return a().getWidth();
        }
        return 0;
    }
}
