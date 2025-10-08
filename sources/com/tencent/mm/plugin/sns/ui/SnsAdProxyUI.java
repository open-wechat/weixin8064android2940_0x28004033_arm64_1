package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DealQBarStrEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import wq4.nk5;
import wq4.sj5;
import wq4.uj5;

/* loaded from: classes9.dex */
public class SnsAdProxyUI extends MMFragmentActivity {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f157030f = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f157031e = false;

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        SnsMethodCalculate.markStartTimeMs("getResources", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        if (getAssets() == null || com.tencent.mm.sdk.platformtools.a3.f181964e == null) {
            Resources resources = super.getResources();
            SnsMethodCalculate.markEndTimeMs("getResources", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
            return resources;
        }
        Resources resources2 = com.tencent.mm.sdk.platformtools.a3.f181964e;
        SnsMethodCalculate.markEndTimeMs("getResources", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        return resources2;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        uj5 uj5Var;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdBlankUI", "intent null!", null);
            finish();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
            return;
        }
        int intExtra = intent.getIntExtra("action_type", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdBlankUI", "action=" + intExtra, null);
        if (intExtra < 0) {
            finish();
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("delAction", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdBlankUI", "delAction\uff0c action=" + intExtra, null);
        if (intExtra == 1) {
            DealQBarStrEvent dealQBarStrEvent = new DealQBarStrEvent();
            dl.s3 s3Var = dealQBarStrEvent.f51426g;
            s3Var.f214054b = this;
            s3Var.f214053a = intent.getStringExtra("qrcodeStr");
            s3Var.f214055c = intent.getIntExtra("qrcodeType", 0);
            s3Var.f214056d = intent.getIntExtra("qrcodeVer", 0);
            s3Var.f214061i = 30;
            String stringExtra = intent.getStringExtra("aid");
            int intExtra2 = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            int intExtra3 = intent.getIntExtra("ad_scene", 0);
            wq4.s2 s2Var = new wq4.s2();
            s2Var.f409520e = pw3.x0.E0(stringExtra);
            s2Var.f409519d = intExtra3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdBlankUI", "aid is " + stringExtra + ", scene is " + intExtra2 + ", adScene is " + intExtra3 + ", long type aid is " + s2Var.f409520e, null);
            v80.d2 d2Var = (v80.d2) ((w80.i2) bv4.n0.c(w80.i2.class));
            d2Var.getClass();
            d2Var.aa(dealQBarStrEvent);
            nk5 nk5Var = s3Var.f214068p.f408079d;
            nk5Var.f405721d = intExtra2;
            nk5Var.f405725h = s2Var;
            dealQBarStrEvent.e();
            this.f157031e = true;
            com.tencent.mm.sdk.platformtools.x3.i(new td(this), 2000L);
        } else if (intExtra == 2) {
            String stringExtra2 = intent.getStringExtra(gl.d4.COL_USERNAME);
            String stringExtra3 = intent.getStringExtra("url");
            String stringExtra4 = intent.getStringExtra("sceneNote");
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            dl.jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = stringExtra2;
            jxVar.f213337b = stringExtra3;
            jxVar.f213339d = 1084;
            jxVar.f213340e = stringExtra4;
            jxVar.f213341f = this;
            startAppBrandUIFromOuterEvent.e();
            finish();
        } else {
            String str = "";
            if (intExtra == 3) {
                SnsMethodCalculate.markStartTimeMs("doOpenProfile", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
                byte[] byteArrayExtra = intent.getByteArrayExtra("searchContactResponseByte");
                String stringExtra5 = intent.getStringExtra("searchWord");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (stringExtra5 == null) {
                    stringExtra5 = "";
                }
                try {
                    uj5Var = new uj5();
                    linkedList = uj5Var.E;
                    uj5Var.parseFrom(byteArrayExtra);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdBlankUI", "doOpenProfile, query=" + stringExtra5 + ", count=" + uj5Var.D, null);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdBlankUI", "parse GetWXUserNameResp exp=" + th6.toString(), null);
                }
                if (uj5Var.D <= 0) {
                    String strG = yy0.j1.g(uj5Var.f411670d);
                    if (strG != null) {
                        str = strG;
                    }
                    if (str.length() > 0) {
                        Intent intent2 = new Intent();
                        ((nt0.h0) ((vj.s6) bv4.n0.c(vj.s6.class))).da(intent2, uj5Var, 182);
                        intent2.putExtra("Contact_Scene", 182);
                        intent2.putExtra("add_more_friend_search_scene", 2);
                        oq4.l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                    }
                } else if (linkedList.isEmpty()) {
                    tw4.e1.o(this, R.string.icr, 0, true, null);
                    SnsMethodCalculate.markEndTimeMs("doOpenProfile", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
                    finish();
                } else {
                    Intent intent3 = new Intent();
                    ((nt0.h0) ((vj.s6) bv4.n0.c(vj.s6.class))).aa(intent3, (sj5) linkedList.getFirst(), 182);
                    oq4.l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
                }
                SnsMethodCalculate.markEndTimeMs("doOpenProfile", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
                finish();
            } else if (intExtra == 4) {
                SnsMethodCalculate.markStartTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
                try {
                    String stringExtra6 = intent.getStringExtra("finderUsername");
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (stringExtra6 == null) {
                        stringExtra6 = "";
                    }
                    String stringExtra7 = intent.getStringExtra("uxInfo");
                    if (stringExtra7 == null) {
                        stringExtra7 = "";
                    }
                    String stringExtra8 = intent.getStringExtra("snsIdStr");
                    if (stringExtra8 != null) {
                        str = stringExtra8;
                    }
                    nr3.u4.g(this, stringExtra6, stringExtra7, str, intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0));
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdBlankUI", "doJumpToFinderProfileUI, exp=" + th7.toString(), null);
                }
                SnsMethodCalculate.markEndTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
                finish();
            } else {
                finish();
            }
        }
        SnsMethodCalculate.markEndTimeMs("delAction", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        super.onStop();
        if (this.f157031e && !isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdBlankUI", "finish, onStop", null);
            this.f157031e = false;
            finish();
            overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
    }
}
