package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Looper;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.widget.MMWebView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLivePrecheckLicenseUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/xb", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderLivePrecheckLicenseUI extends MMLiveFinderUI {
    public static final /* synthetic */ int F = 0;
    public boolean B;
    public int C;
    public long D;

    /* renamed from: s, reason: collision with root package name */
    public MMWebView f103613s;

    /* renamed from: u, reason: collision with root package name */
    public Button f103615u;

    /* renamed from: v, reason: collision with root package name */
    public qp2.f f103616v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.network.r0 f103617w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f103618x;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f103614t = oh5.h.a(new dc(this));

    /* renamed from: y, reason: collision with root package name */
    public String f103619y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f103620z = "";
    public int A = 5;
    public final com.tencent.mm.sdk.platformtools.e4 E = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new cc(this), true);

    public final void U6(String str) {
        if (com.tencent.mm.sdk.platformtools.w4.i(getContext()) == -1) {
            StringBuilder sb6 = new StringBuilder("licenseLoadUrl but non network, onNetworkChange is null:");
            sb6.append(this.f103617w == null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePrecheckLicenseUI", sb6.toString(), null);
            if (this.f103617w == null) {
                this.f103617w = new bc(this);
                rg0.j1.n().a(this.f103617w);
                return;
            }
            return;
        }
        if (this.f103618x) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePrecheckLicenseUI", "licenseLoadUrl " + str + " but haveLoadWebView!", null);
            return;
        }
        this.f103618x = true;
        MMWebView mMWebView = this.f103613s;
        if (mMWebView != null) {
            mMWebView.post(new ac(this, str));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "licenseLoadUrl " + str + '!', null);
    }

    public final void V6() {
        if (kotlin.jvm.internal.o.b(this.f103619y, "TYPE_STANDARD") && this.A <= 0) {
            Intent intent = new Intent();
            intent.putExtra("KEY_COUNTDOWN_FINISH", true);
            setResult(0, intent);
        }
        finish();
    }

    public final void W6() {
        Button button = this.f103615u;
        if (button == null) {
            return;
        }
        button.setText(kotlin.jvm.internal.o.b(this.f103619y, "TYPE_LICENSE") ? this.A <= 0 ? getResources().getString(R.string.e5q) : getResources().getString(R.string.e5p, Integer.valueOf(this.A)) : this.A <= 0 ? getResources().getString(R.string.e5m) : getResources().getString(R.string.e5l, Integer.valueOf(this.A)));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ax_;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_COUNTDOWN_FINISH", false) : false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "onActivityResult requestCode:" + i16 + ", resultCode:" + i17 + ", standardCountdownFinish:" + booleanExtra, null);
        if (i16 == 1001) {
            if (i17 == -1) {
                setResult(-1);
                finish();
            }
            this.B = booleanExtra;
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        V6();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0138  */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLivePrecheckLicenseUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePrecheckLicenseUI", "onDestroy", null);
        super.onDestroy();
        this.E.d();
        MMWebView mMWebView = this.f103613s;
        if (mMWebView != null) {
            mMWebView.destroy();
        }
        this.f103613s = null;
        com.tencent.mm.network.r0 r0Var = this.f103617w;
        if (r0Var != null) {
            rg0.j1.n().d(r0Var);
        }
        qp2.f fVar = this.f103616v;
        if (fVar != null) {
            fVar.b();
        }
        this.f103616v = null;
    }
}
