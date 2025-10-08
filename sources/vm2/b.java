package vm2;

import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.view.FinderExtendReadingView;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import vi2.g1;
import vi2.h1;

/* loaded from: classes2.dex */
public abstract class b implements j0, k1 {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f384639d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderJumperView f384640e;

    /* renamed from: f, reason: collision with root package name */
    public FinderJumpInfo f384641f;

    /* renamed from: g, reason: collision with root package name */
    public i0 f384642g;

    public b(AppCompatActivity activity, FinderJumperView jumpView) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        this.f384639d = activity;
        this.f384640e = jumpView;
        e();
        f();
    }

    @Override // b32.k1
    public void L0(q12.b account) {
        kotlin.jvm.internal.o.g(account, "account");
        h(this.f384641f);
    }

    @Override // vm2.j0
    public void b() {
    }

    public boolean c() {
        return true;
    }

    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        this.f384640e.setVisibility(0);
        f();
        j();
    }

    public void e() {
    }

    public void f() throws Resources.NotFoundException {
        int dimensionPixelSize = this.f384639d.getResources().getDimensionPixelSize(R.dimen.f36539dj);
        FinderJumperView finderJumperView = this.f384640e;
        finderJumperView.setMinimumHeight(dimensionPixelSize);
        finderJumperView.setOnClickListener(new a(this));
    }

    public void g() {
        j0.a(this, null, 1, null);
    }

    public void h(FinderJumpInfo finderJumpInfo) {
        FinderExtendReadingView finderExtendReadingView;
        this.f384641f = finderJumpInfo;
        boolean z16 = finderJumpInfo != null && c();
        if (!z16 || finderJumpInfo == null) {
            FinderJumperView finderJumperView = this.f384640e;
            finderJumperView.setVisibility(8);
            finderJumperView.defaultTitle = "";
            finderJumperView.defaultIconId = 0;
            finderJumperView.filledIconId = 0;
            finderJumperView.filledTextColor = true;
            finderJumperView.defaultIconColor = finderJumperView.f123380d;
            finderJumperView.filledIconColor = finderJumperView.f123381e;
            finderJumperView.b();
            finderJumperView.a(null);
        } else {
            d(finderJumpInfo);
        }
        i0 i0Var = this.f384642g;
        if (i0Var != null) {
            h1 h1Var = (h1) i0Var;
            if (z16) {
                h1Var.f382268f = this;
            } else {
                h1Var.f382268f = null;
                if (h1Var.f382266d) {
                    AppCompatActivity activity = h1Var.getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).n4(new Intent(), getClass().getName());
                }
            }
            AppCompatActivity activity2 = h1Var.getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            g1 g1Var = (g1) d05.z.f207384a.a(activity2).a(g1.class);
            if (z16) {
                wm2.n nVar = g1Var.f382252e;
                finderExtendReadingView = nVar != null ? nVar.f393633n : null;
                if (finderExtendReadingView != null) {
                    finderExtendReadingView.setVisibility(8);
                }
                g1Var.J3();
                return;
            }
            wm2.n nVar2 = g1Var.f382252e;
            finderExtendReadingView = nVar2 != null ? nVar2.f393633n : null;
            if (finderExtendReadingView == null) {
                return;
            }
            finderExtendReadingView.setVisibility(0);
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }
}
