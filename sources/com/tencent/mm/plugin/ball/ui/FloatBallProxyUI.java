package com.tencent.mm.plugin.ball.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.n9;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(7)
/* loaded from: classes13.dex */
public class FloatBallProxyUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public i1 f87851e;

    /* renamed from: f, reason: collision with root package name */
    public int f87852f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f87853g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f87854h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f87855i = false;

    /* renamed from: m, reason: collision with root package name */
    public BallInfo f87856m = null;

    public static void K6(FloatBallProxyUI floatBallProxyUI, int i16) {
        if (floatBallProxyUI.f87853g) {
            m2.j("MicroMsg.FloatBallProxyUI", "sendResult, has sent result, resultCode:%s", Integer.valueOf(i16));
            return;
        }
        ResultReceiver resultReceiver = (ResultReceiver) floatBallProxyUI.getIntent().getParcelableExtra("key_result_callback");
        if (resultReceiver != null) {
            floatBallProxyUI.f87853g = true;
            m2.j("MicroMsg.FloatBallProxyUI", "sendResult, resultCode:%s", Integer.valueOf(i16));
            resultReceiver.send(i16, null);
        }
    }

    public static void L6(Context context, final int i16, BallInfo ballInfo, boolean z16, final v0 v0Var) throws Resources.NotFoundException {
        if (1 == i16) {
            if (context == null) {
                context = a3.f181960a;
            }
            String string = context.getResources().getString(R.string.fan);
            String string2 = context.getResources().getString(R.string.ntu);
            r1 r1Var = new r1(context);
            r1Var.g(string);
            r1Var.n(string2);
            r1Var.l(new r(v0Var, i16));
            r1Var.j(context.getResources().getString(R.string.f46319sg));
            r1Var.i(new q(v0Var, i16));
            r1Var.o();
            return;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        Intent intent = new Intent(context, (Class<?>) FloatBallProxyUI.class);
        if (ballInfo != null) {
            intent.putExtra("key_ball_info", ballInfo);
        }
        intent.putExtra("key_can_message_ball", z16);
        intent.putExtra("key_proxy_mode", i16);
        intent.putExtra("key_result_callback", new ResultReceiver(q3.createFreeHandler(Looper.getMainLooper())) { // from class: com.tencent.mm.plugin.ball.ui.FloatBallProxyUI.1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i17, Bundle bundle) {
                v0 v0Var2 = v0Var;
                if (v0Var2 != null) {
                    v0Var2.a(i16, i17);
                }
            }
        });
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ball/ui/FloatBallProxyUI", "showFloatBallProxyUI", "(Landroid/content/Context;ILcom/tencent/mm/plugin/ball/model/BallInfo;ZLcom/tencent/mm/plugin/ball/ui/OnFloatBallProxyUIResultCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/ball/ui/FloatBallProxyUI", "showFloatBallProxyUI", "(Landroid/content/Context;ILcom/tencent/mm/plugin/ball/model/BallInfo;ZLcom/tencent/mm/plugin/ball/ui/OnFloatBallProxyUIResultCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void M6(int i16, int i17) throws Resources.NotFoundException {
        String string = getResources().getString(i16);
        String string2 = getResources().getString(i17);
        this.f87854h = false;
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(string);
        r1Var.n(string2);
        r1Var.l(new w(this));
        r1Var.j(a3.f181960a.getResources().getString(R.string.f46319sg));
        r1Var.i(new v(this));
        r1Var.o();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        n9.e(getWindow());
        n9.c(getWindow(), false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (getIntent() == null) {
            finish();
        }
        int intExtra = getIntent().getIntExtra("key_proxy_mode", 1);
        this.f87852f = intExtra;
        if (intExtra == 1) {
            M6(R.string.fan, R.string.ntu);
        } else if (intExtra == 2) {
            this.f87851e = new i1((Context) this, 1, true);
            this.f87851e.q(getString(R.string.f47978fb4), 17, 0);
            i1 i1Var = this.f87851e;
            i1Var.f198461i = new s(this);
            i1Var.f198469q = new t(this);
            i1Var.p(new u(this));
            this.f87851e.u();
        } else if (intExtra == 3) {
            M6(R.string.f47979fb5, R.string.fao);
        }
        this.f87856m = (BallInfo) getIntent().getParcelableExtra("key_ball_info");
        this.f87855i = getIntent().getBooleanExtra("key_can_message_ball", false);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        supportRequestWindowFeature(1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i1 i1Var = this.f87851e;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        this.f87851e.t();
        this.f87851e = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.FloatBallProxyUI", "onPause proxyType: %d, hasConfirmed: %b, canAddMessageBall: %b, ballInfo: %s", Integer.valueOf(this.f87852f), Boolean.valueOf(this.f87854h), Boolean.valueOf(this.f87855i), this.f87856m);
        if (this.f87852f != 1 || this.f87854h || !this.f87855i || this.f87856m == null) {
            return;
        }
        com.tencent.mm.plugin.ball.service.s.E0().j0(this.f87856m);
    }
}
