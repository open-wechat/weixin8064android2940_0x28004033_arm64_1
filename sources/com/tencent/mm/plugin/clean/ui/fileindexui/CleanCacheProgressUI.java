package com.tencent.mm.plugin.clean.ui.fileindexui;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import ho1.f0;
import ho1.o;
import ko1.f1;
import kotlin.Metadata;
import kq1.a;
import lq1.v;
import nt0.p7;
import oh5.l;
import p55.d;
import ph5.c1;
import rd5.t0;
import rg0.a2;

@a2
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "Lho1/o;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes10.dex */
public final class CleanCacheProgressUI extends VASActivity implements o {

    /* renamed from: e, reason: collision with root package name */
    public final f0 f90284e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressBar f90285f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f90286g;

    /* renamed from: h, reason: collision with root package name */
    public View f90287h;

    /* renamed from: i, reason: collision with root package name */
    public String f90288i;

    /* renamed from: m, reason: collision with root package name */
    public long f90289m;

    /* renamed from: n, reason: collision with root package name */
    public long f90290n;

    public CleanCacheProgressUI() {
        m mVarC = n0.c(p7.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.CleanService");
        this.f90284e = (f0) mVarC;
        this.f90288i = "";
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        View view = this.f90287h;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        if (view.getVisibility() == 0) {
            ((a) ((v) n0.c(v.class))).yc("cache_remove_back", "view_clk", c1.j(new l("cache_remove_sessionid", this.f90288i), new l("cache_removed_size", Long.valueOf(this.f90289m)), new l("cache_remove_size", Long.valueOf(this.f90290n))), 32903);
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e0l;
    }

    @Override // ho1.o
    public void l4(boolean z16, boolean z17, long j16, long j17) {
        ((t0) t0.f344539d).B(new f1(this, j16, j17, z16, z17));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01ae  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r33) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 785
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f90284e.ma(this);
        super.onDestroy();
    }
}
