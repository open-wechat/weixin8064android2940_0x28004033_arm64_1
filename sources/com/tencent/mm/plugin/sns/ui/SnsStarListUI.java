package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsUserBehaviourInfoStruct;
import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsStarListUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes4.dex */
public final class SnsStarListUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public boolean f157634e;

    /* renamed from: f, reason: collision with root package name */
    public String f157635f = "";

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        if (!(keyEvent != null && keyEvent.getKeyCode() == 4) || keyEvent.getAction() != 0) {
            boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
            return zDispatchKeyEvent;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUI", "back press in starList UI", null);
        Intent intent = new Intent();
        SnsStarListUIC snsStarListUIC = (SnsStarListUIC) d05.z.f207384a.a(this).a(SnsStarListUIC.class);
        snsStarListUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("getCurrentCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markEndTimeMs("getCurrentCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        intent.putExtra("sns_cmd_list", snsStarListUIC.f152799q);
        setResult(-1, intent);
        finish();
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        return R.layout.ctp;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        SnsMethodCalculate.markStartTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        Set setY0 = ph5.z.y0(new Class[]{SnsStarListDataUIC.class, SnsStarListUIC.class});
        SnsMethodCalculate.markEndTimeMs("importUIComponents", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        return setY0;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        this.f157634e = getIntent().getBooleanExtra("KEY_IS_SELF", false);
        String stringExtra = getIntent().getStringExtra("KEY_USER_NAME");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f157635f = stringExtra;
        SnsMethodCalculate.markStartTimeMs("setStarListUITitle", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        if (this.f157634e) {
            setMMTitle(R.string.f49009jf4);
        } else {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) com.tencent.mm.plugin.sns.model.l4.Ta()).n(this.f157635f, true);
            String strV0 = pw3.x0.v0(d3VarN != null ? d3VarN.l2() : this.f157635f);
            String strR = is4.a.r(this, R.string.f49010jf5);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            String str = String.format(strR, Arrays.copyOf(new Object[]{strV0}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            setMMTitle(str);
        }
        setBackBtn(new go(this), R.raw.actionbar_icon_dark_back);
        SnsMethodCalculate.markEndTimeMs("setStarListUITitle", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        SnsMethodCalculate.markStartTimeMs("setInitRptData", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        boolean zH = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h(this.f157635f);
        gx3.y0 y0Var = gx3.y0.f256936a;
        SnsMethodCalculate.markStartTimeMs("getCurrentStruct", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct = gx3.y0.f256939d;
        SnsMethodCalculate.markEndTimeMs("getCurrentStruct", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        snsUserBehaviourInfoStruct.f57852f = zH ? 1L : 0L;
        SnsMethodCalculate.markStartTimeMs("getCurrentStruct", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStruct2 = gx3.y0.f256939d;
        SnsMethodCalculate.markEndTimeMs("getCurrentStruct", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        snsUserBehaviourInfoStruct2.f57850d = snsUserBehaviourInfoStruct2.b("OwnerUsername", this.f157635f, true);
        SnsMethodCalculate.markEndTimeMs("setInitRptData", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUI", "initData >> " + this.f157634e, null);
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        super.onStart();
        gx3.y0 y0Var = gx3.y0.f256936a;
        SnsMethodCalculate.markStartTimeMs("albumPageStart", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        gx3.y0.f256944i = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("albumPageStart", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
        super.onStop();
        gx3.y0 y0Var = gx3.y0.f256936a;
        SnsMethodCalculate.markStartTimeMs("albumPageStop", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        if (gx3.y0.f256944i != 0) {
            gx3.y0.f256945j += System.currentTimeMillis() - gx3.y0.f256944i;
            gx3.y0.f256944i = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("albumPageStop", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsStarListUI");
    }
}
