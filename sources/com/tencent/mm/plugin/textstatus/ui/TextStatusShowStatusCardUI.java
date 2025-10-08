package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import kotlin.Metadata;
import org.json.JSONException;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusShowStatusCardUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/df", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextStatusShowStatusCardUI extends MMSecDataActivity {

    /* renamed from: g, reason: collision with root package name */
    public static final df f163754g = new df(null);

    /* renamed from: h, reason: collision with root package name */
    public static b64.f f163755h;

    /* renamed from: i, reason: collision with root package name */
    public static String f163756i;

    /* renamed from: m, reason: collision with root package name */
    public static String f163757m;

    /* renamed from: e, reason: collision with root package name */
    public s44.n0 f163758e;

    /* renamed from: f, reason: collision with root package name */
    public int f163759f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d0_;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusShowStatusCardUI", "onCreate: ", null);
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        getWindow().setNavigationBarColor(getResources().getColor(R.color.f35355w));
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        this.f163759f = getIntent().getIntExtra("KEY_ACTION", 0);
        b64.f fVar = f163755h;
        if (fVar != null && (str = f163756i) != null) {
            s44.f1 f1Var = new s44.f1();
            f1Var.d(true);
            f1Var.e(true);
            f1Var.r(true);
            f1Var.i(false);
            f1Var.f351826g = 11;
            f1Var.f351823d |= 32;
            f1Var.s(true);
            f1Var.c(false);
            f1Var.h(false);
            f1Var.b(true);
            f1Var.f(false);
            f1Var.g(true);
            f1Var.o(true);
            f1Var.f351824e = true;
            f1Var.f351825f = true;
            f1Var.m(true);
            f1Var.l(true);
            f1Var.f351823d |= 1024;
            e3 e3Var = new e3(this, f1Var);
            s44.p0.g3(e3Var, str, fVar, null, 4, null);
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.f41932hy4);
            if (viewGroup != null) {
                viewGroup.addView(e3Var.f163929m);
                try {
                    e3Var.u(e3Var.A);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n(e3Var.f163923e, th6, "update handleThirdBack failed", new Object[0]);
                }
                viewGroup.postDelayed(new ef(this, fVar, viewGroup, str), 150L);
            }
            e3Var.f163944u1 = new ff(this);
            this.f163758e = e3Var;
            f64.o.g(f64.o.f226133a, this, 1L, null, fVar, 0L, 0L, 0L, 0L, null, null, f1Var.f351826g, 1012, null);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.TextStatusCardFeedsActivity);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "TextStatusShowStatusCardUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.TextState);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 28809);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f163756i = null;
        f163755h = null;
        f163757m = null;
        s44.n0 n0Var = this.f163758e;
        if (n0Var != null) {
            ((e3) n0Var).d();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        s44.n0 n0Var = this.f163758e;
        if (n0Var != null) {
            ((e3) n0Var).f();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        s44.n0 n0Var = this.f163758e;
        if (n0Var != null) {
            ((e3) n0Var).b();
        }
        s44.n0 n0Var2 = this.f163758e;
        if (n0Var2 != null) {
            ((e3) n0Var2).X2(false);
        }
    }
}
