package com.tencent.mm.plugin.kidswatch.ui.login;

import android.os.Bundle;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import fz2.d;
import gz2.j;
import hz2.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.b2;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import tw4.a;
import wk5.i0;

@a(35)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/login/KidsWatchEntranceUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchEntranceUI extends MMActivity implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public String f134630e;

    /* renamed from: f, reason: collision with root package name */
    public String f134631f;

    /* renamed from: g, reason: collision with root package name */
    public String f134632g;

    /* renamed from: h, reason: collision with root package name */
    public final g f134633h = h.a(new b(this));

    public final d K6() {
        return (d) ((n) this.f134633h).getValue();
    }

    public final boolean L6(String str) {
        char c16 = x8.K0(str) ? '\b' : d3.b4(str) ? (char) 3 : d3.a4(str) ? (char) 5 : (b2.S(str) || d3.t4(str) || d3.H4(str)) ? (char) 4 : d3.A3(str) ? (char) 6 : i0.w(str, "gh_", false) ? (char) 7 : d3.E4(str) ? (char) 2 : (char) 1;
        return (1 == c16) | (2 == c16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bmw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        m2.j("MicroMsg.KidsWatchEntranceUI", "initView", null);
        setMMTitle("");
        this.f134630e = getIntent().getStringExtra("intent.key.login.url");
        this.f134631f = getIntent().getStringExtra("intent.key.device.name");
        KidsWatchHeadComponent kidsWatchHeadComponent = K6().f234314b;
        String string = getString(R.string.g7n);
        o.f(string, "getString(...)");
        kidsWatchHeadComponent.setTitle(string);
        K6().f234314b.setCloseBtnCallBack(new hz2.a(this));
        K6().f234314b.f134635e.f234305c.setVisibility(0);
        ProgressBar progressBar = K6().f234315c;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        m2.j("MicroMsg.KidsWatchEntranceUI", "doLoginConfirmGet, url:" + this.f134630e + ", device:" + this.f134631f, null);
        j1.d().a(5218, this);
        j1.d().g(new j(this.f134630e, this.f134631f));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        supportActionBar.o();
        setSelfNavigationBarVisible(8);
        setActionbarColor(getContext().getResources().getColor(R.color.YellowK));
        setNavigationbarColor(getContext().getResources().getColor(R.color.YellowK));
        initView();
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        K6().f234315c.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03ce  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r24, int r25, java.lang.String r26, com.tencent.mm.modelbase.n1 r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchEntranceUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
