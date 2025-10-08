package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.u20;

/* loaded from: classes8.dex */
public class ib extends n8 {

    /* renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f79805s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ hb f79806t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(hb hbVar, String str, int i16, int i17, String str2, String str3, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, ICommLibReader iCommLibReader, QualitySession qualitySession, u20 u20Var) {
        super(str, i16, i17, str2, str3, wxaAttributes$WxaVersionInfo, iCommLibReader, qualitySession, u20Var);
        this.f79806t = hbVar;
        this.f79805s = new AtomicBoolean(false);
    }
}
