package com.tencent.mm.plugin.sns.ui.flexible;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import ji1.h0;
import kotlin.Metadata;
import p55.d;
import ph5.z;
import tw4.a;
import ty3.f0;
import ty3.g;
import ty3.h;
import ty3.j;
import ty3.j0;
import ty3.k0;
import ty3.l0;
import ty3.p;
import ty3.v;
import vt.i0;
import wt.e0;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/flexible/SnsFlexibleVideoActivity;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "ty3/l0", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes3.dex */
public final class SnsFlexibleVideoActivity extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f158575e = new l0(null);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        return R.layout.dwx;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        SnsMethodCalculate.markStartTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        Set setY0 = z.y0(new Class[]{k0.class, f0.class, p.class, j0.class, g.class, j.class, h.class, v.class});
        SnsMethodCalculate.markEndTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        return setY0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("initWindowStyle", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        try {
            hideTitleView();
            getWindow().setFlags(201327616, 201327616);
            getWindow().addFlags(128);
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsFlexibleVideoActivity", e16, "initWindowStyle error", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("initWindowStyle", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        m2.j("MicroMsg.SnsFlexibleVideoActivity", "[" + hashCode() + "]onCreate", null);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        super.onDestroy();
        m2.j("MicroMsg.SnsFlexibleVideoActivity", "[" + hashCode() + "]onDestroy", null);
        try {
            getWindow().clearFlags(128);
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsFlexibleVideoActivity", e16, "clearFlags error", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        super.onPause();
        m2.j("MicroMsg.SnsFlexibleVideoActivity", "[" + hashCode() + "]onPause", null);
        h0.b();
        ((i0) ((e0) n0.c(e0.class))).da().m0();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
        super.onResume();
        m2.j("MicroMsg.SnsFlexibleVideoActivity", "[" + hashCode() + "]onResume", null);
        h0.a(true, true, true);
        ((i0) ((e0) n0.c(e0.class))).da().e0();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.flexible.SnsFlexibleVideoActivity");
    }
}
