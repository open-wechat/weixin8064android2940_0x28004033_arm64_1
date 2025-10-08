package com.tencent.mm.plugin.kidswatch.ui.reg;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.ui.MMActivity;
import fz2.k;
import iz2.b0;
import iz2.c0;
import iz2.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import tw4.a;

@a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegSuccessUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchRegSuccessUI extends MMActivity {

    /* renamed from: e */
    public String f134702e;

    /* renamed from: f */
    public String f134703f;

    /* renamed from: g */
    public String f134704g;

    /* renamed from: h */
    public final g f134705h = h.a(new d0(this));

    public final k K6() {
        return (k) ((n) this.f134705h).getValue();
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
        return R.layout.bn4;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        KidsWatchHeadComponent kidsWatchHeadComponent = K6().f234373e;
        String string = getString(R.string.g7n);
        o.f(string, "getString(...)");
        kidsWatchHeadComponent.setTitle(string);
        K6().f234373e.setCloseBtnCallBack(new b0(this));
        String stringExtra = getIntent().getStringExtra("intent.key.login.url");
        o.d(stringExtra);
        this.f134702e = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("intent.key.reg.nickname");
        o.d(stringExtra2);
        this.f134703f = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("intent.key.reg.openid");
        o.d(stringExtra3);
        this.f134704g = stringExtra3;
        Object[] objArr = new Object[1];
        String str = this.f134703f;
        if (str == null) {
            o.o("nickname");
            throw null;
        }
        objArr[0] = str;
        String string2 = getString(R.string.g8m, objArr);
        o.f(string2, "getString(...)");
        K6().f234371c.setText(string2);
        K6().f234372d.setOnClickListener(new c0(this));
        jz2.a aVar = jz2.a.f284892a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        aVar.c(context, K6().f234374f, K6().f234370b);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        supportActionBar.o();
        setSelfNavigationBarVisible(8);
        setActionbarColor(getContext().getResources().getColor(R.color.YellowK));
        setNavigationbarColor(getContext().getResources().getColor(R.color.YellowK));
        initView();
        overridePendingTransition(R.anim.df, R.anim.p);
    }
}
