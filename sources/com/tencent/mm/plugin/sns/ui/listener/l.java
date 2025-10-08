package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.mmdata.rpt.WechatWorkSnsStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.p2;
import r53.i3;
import rg0.j1;
import tw4.t4;

/* loaded from: classes4.dex */
public class l implements t4 {

    /* renamed from: d */
    public final /* synthetic */ SnsInfo f159827d;

    /* renamed from: e */
    public final /* synthetic */ String f159828e;

    /* renamed from: f */
    public final /* synthetic */ String f159829f;

    /* renamed from: g */
    public final /* synthetic */ m f159830g;

    public l(m mVar, SnsInfo snsInfo, String str, String str2) {
        this.f159830g = mVar;
        this.f159827d = snsInfo;
        this.f159828e = str;
        this.f159829f = str2;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2");
        int itemId = menuItem.getItemId();
        m mVar = this.f159830g;
        SnsInfo snsInfo = this.f159827d;
        if (itemId == 0) {
            Intent intent = new Intent();
            intent.putExtra("sns_permission_snsinfo_svr_id", snsInfo == null ? 0L : snsInfo.field_snsId);
            intent.putExtra("sns_permission_userName", this.f159828e);
            intent.putExtra("sns_permission_anim", true);
            intent.putExtra("sns_permission_block_scene", 5);
            oq4.l.n(i.s(mVar.f159832d), Scopes.PROFILE, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_set_default_chatonly, 0) == 0 ? ".ui.PermissionSettingUI" : ".ui.PermissionSettingUI2", intent, 11);
        } else if (itemId == 1) {
            a2 a2VarIc = l4.ic();
            String str = this.f159829f;
            SnsInfo snsInfoJ1 = a2VarIc.J1(str);
            if (snsInfoJ1 == null) {
                m2.j("MicroMsg.TimelineClickListener", "error get snsinfo by id " + str, null);
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2");
                return;
            }
            m2.j("MicroMsg.TimelineClickListener", "expose id " + snsInfoJ1.getSnsId() + " " + snsInfoJ1.field_userName, null);
            if (qy1.d.g().l("clicfg_sns_expose_config_switch_android", false, false, true)) {
                i40.d0 d0Var = new i40.d0();
                Bundle bundle = new Bundle();
                d0Var.f266620a = "wxalited4df4810a40b1d9ddc0cbea44d263fd9";
                d0Var.f266622c = "{\"scene\":33}";
                bundle.putString("k_username", snsInfoJ1.field_userName);
                bundle.putLong("k_expose_msg_id", snsInfoJ1.field_snsId);
                d0Var.f266626g = bundle;
                m2.j("MicroMsg.TimelineClickListener", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(i.s(mVar.f159832d), d0Var, new k(this, snsInfoJ1));
            } else {
                Intent intent2 = new Intent();
                intent2.putExtra("k_expose_msg_id", snsInfoJ1.field_snsId);
                intent2.putExtra("k_username", snsInfoJ1.field_userName);
                intent2.putExtra("showShare", false);
                intent2.putExtra("rawUrl", String.format(p2.f196340a, 33));
                oq4.l.j(i.s(mVar.f159832d), "webview", ".ui.tools.WebViewUI", intent2, null);
            }
            j1.i();
            d3 d3VarF0 = ((u1) ((i3) j1.s(i3.class))).fa().f0(snsInfo.getUserName());
            if (d3VarF0 != null && d3.d4(snsInfo.getUserName()) && "3552365301".equals(d3VarF0.V0())) {
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                String userName = snsInfoJ1.getUserName();
                l0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("reportWechatWorkExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                WechatWorkSnsStruct wechatWorkSnsStruct = new WechatWorkSnsStruct();
                wechatWorkSnsStruct.f60075f = wechatWorkSnsStruct.b("OpenimUsername", userName, true);
                wechatWorkSnsStruct.f60073d = 3L;
                wechatWorkSnsStruct.f60074e = 1L;
                wechatWorkSnsStruct.k();
                SnsMethodCalculate.markEndTimeMs("reportWechatWorkExpose", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2");
    }
}
