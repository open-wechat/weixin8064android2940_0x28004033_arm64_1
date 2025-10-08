package com.tencent.mm.plugin.sns.ui.improve.component;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class o implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f159064a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f159065b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImproveEventUIC f159066c;

    public o(long j16, String str, ImproveEventUIC improveEventUIC) {
        this.f159064a = j16;
        this.f159065b = str;
        this.f159066c = improveEventUIC;
    }

    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$handleFeedReport$1");
        Intent intent = new Intent();
        intent.putExtra("k_expose_msg_id", this.f159064a);
        intent.putExtra("k_username", this.f159065b);
        intent.putExtra("showShare", false);
        String KExposeH5Url = p2.f196340a;
        kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
        String str = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{33}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        intent.putExtra("rawUrl", str);
        oq4.l.j(this.f159066c.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$handleFeedReport$1");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$handleFeedReport$1");
        m2.j("MicroMsg.Improve.EventUIC", "OpenLiteApp success", null);
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ui.improve.component.ImproveEventUIC$handleFeedReport$1");
    }
}
