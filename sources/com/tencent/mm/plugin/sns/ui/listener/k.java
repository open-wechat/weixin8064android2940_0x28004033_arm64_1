package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;

/* loaded from: classes4.dex */
public class k implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f159824a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f159825b;

    public k(l lVar, SnsInfo snsInfo) {
        this.f159825b = lVar;
        this.f159824a = snsInfo;
    }

    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2$1");
        Intent intent = new Intent();
        SnsInfo snsInfo = this.f159824a;
        intent.putExtra("k_expose_msg_id", snsInfo == null ? 0L : snsInfo.field_snsId);
        intent.putExtra("k_username", snsInfo == null ? "" : snsInfo.field_userName);
        intent.putExtra("showShare", false);
        intent.putExtra("rawUrl", String.format(p2.f196340a, 33));
        oq4.l.j(i.s(this.f159825b.f159830g.f159832d), "webview", ".ui.tools.WebViewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2$1");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2$1");
        m2.j("MicroMsg.TimelineClickListener", "OpenLiteApp success", null);
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$10$2$1");
    }
}
