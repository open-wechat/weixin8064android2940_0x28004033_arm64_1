package com.tencent.mm.plugin.sns.ui.wsfold;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveObserverUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldDetailUIV3;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes4.dex */
public final class SnsWsFoldDetailUIV3 extends MMSecDataActivity {

    /* renamed from: f */
    public static final /* synthetic */ int f161479f = 0;

    /* renamed from: e */
    public final oh5.g f161480e;

    public SnsWsFoldDetailUIV3() {
        oh5.h.a(new w(this));
        this.f161480e = oh5.h.a(z.f161598d);
    }

    public static final LifecycleScope L6(SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3) {
        SnsMethodCalculate.markStartTimeMs("access$getScope", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        snsWsFoldDetailUIV3.getClass();
        SnsMethodCalculate.markStartTimeMs("getScope", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        LifecycleScope lifecycleScope = (LifecycleScope) ((oh5.n) snsWsFoldDetailUIV3.f161480e).getValue();
        SnsMethodCalculate.markEndTimeMs("getScope", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        SnsMethodCalculate.markEndTimeMs("access$getScope", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        return lifecycleScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object M6(com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3 r23, int r24, kotlin.coroutines.Continuation r25) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 623
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3.M6(com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        return R.layout.eck;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        SnsMethodCalculate.markStartTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        Set setY0 = ph5.z.y0(new Class[]{v.class, e1.class, com.tencent.mm.plugin.sns.ui.improve.component.l.class, SnsWsFoldInputUIC.class, ImproveEventUIC.class, ImproveObserverUIC.class});
        SnsMethodCalculate.markEndTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        return setY0;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        setMMTitle(R.string.jhz);
        setActionbarColor(is4.a.d(getContext(), R.color.a07));
        setBackBtn(new x(this), R.raw.actionbar_icon_dark_back);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_ws_fold_setting, false)) {
            addIconOptionMenu(0, R.string.o_1, R.raw.icons_outlined_more, new y(this));
            SnsMethodCalculate.markStartTimeMs("reportWsFoldSettingBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
            m2.j("MicroMsg.SnsSpring33050Reporter", "reportWsFoldSettingBtn >> ".concat("view_exp"), null);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("sns_3_dot", "view_exp", ph5.q0.f327432d, 33050);
            SnsMethodCalculate.markEndTimeMs("reportWsFoldSettingBtn", "com.tencent.mm.plugin.sns.spring.SnsSpring33050Reporter");
        }
        SnsMethodCalculate.markEndTimeMs("initActionBar", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        vc5.g.c("MicroMsg.SnsWsFoldDetailUIV3", "[" + hashCode() + "] onCreate");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        super.onDestroy();
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.S();
        oz3.b0 b0Var = oz3.b0.f323496a;
        SnsMethodCalculate.markStartTimeMs("markExitWsDetail", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        oz3.b0.f323499d = oz3.b0.f323497b;
        SnsMethodCalculate.markEndTimeMs("markExitWsDetail", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        vc5.g.c("MicroMsg.SnsWsFoldDetailUIV3", "[" + hashCode() + "] onCreate");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        super.onPause();
        vc5.g.c("MicroMsg.SnsWsFoldDetailUIV3", "[" + hashCode() + "] onCreate");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
        super.onResume();
        vc5.g.c("MicroMsg.SnsWsFoldDetailUIV3", "[" + hashCode() + "] onCreate");
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3");
    }
}
