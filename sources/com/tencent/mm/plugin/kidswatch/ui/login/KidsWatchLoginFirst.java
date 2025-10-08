package com.tencent.mm.plugin.kidswatch.ui.login;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ez2.b;
import fz2.e;
import hz2.l;
import hz2.m;
import hz2.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirst;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchLoginFirst extends MMActivity {

    /* renamed from: e */
    public String f134645e;

    /* renamed from: f */
    public String f134646f;

    /* renamed from: g */
    public String f134647g;

    /* renamed from: h */
    public boolean f134648h;

    /* renamed from: i */
    public int f134649i;

    /* renamed from: m */
    public boolean f134650m;

    /* renamed from: n */
    public b f134651n = b.f224689d;

    /* renamed from: o */
    public final g f134652o = h.a(new p(this));

    public final e K6() {
        return (e) ((n) this.f134652o).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.p, R.anim.dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bmx;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        m2.j("MicroMsg.KidsWatchLoginFirst", "initView", null);
        setMMTitle("");
        String stringExtra = getIntent().getStringExtra("intent.key.login.url");
        o.d(stringExtra);
        this.f134645e = stringExtra;
        this.f134649i = getIntent().getIntExtra("intent.key.kids.cnt", 0);
        this.f134646f = getIntent().getStringExtra("intent.key.device.name");
        this.f134647g = getIntent().getStringExtra("intent.key.ok.session.list");
        this.f134648h = getIntent().getBooleanExtra("intent.key.ok.reg.btn", false);
        this.f134650m = getIntent().getBooleanExtra("intent.key.need.show.syncmsg.btn", false);
        K6().f234317b.setCloseBtnCallBack(new l(this));
        K6().f234317b.f134635e.f234305c.setVisibility(0);
        Button button = K6().f234318c;
        o.d(button);
        button.setOnClickListener(new m(this));
        LinearLayout linearLayout = K6().f234319d;
        if (linearLayout != null) {
            linearLayout.setVisibility(this.f134648h ? 0 : 4);
        }
        TextView textView = K6().f234320e;
        o.d(textView);
        textView.setOnClickListener(new hz2.o(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        supportActionBar.o();
        initView();
        overridePendingTransition(R.anim.df, R.anim.p);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            m2.j("KidsWatchUtil", "setWindowStyle, activity:" + this + ", isShowStatusBar:true, isShowNavigationBar: false", null);
            getWindow().getDecorView().setSystemUiVisibility(5890);
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setStatusBarColor(0);
            getWindow().setNavigationBarColor(0);
            getWindow().setFormat(-3);
        }
    }
}
