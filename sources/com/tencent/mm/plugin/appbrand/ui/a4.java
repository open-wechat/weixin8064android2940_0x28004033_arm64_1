package com.tencent.mm.plugin.appbrand.ui;

import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.CronetRequestCompletionListener;

/* loaded from: classes8.dex */
public final class a4 implements CronetRequestCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f84270a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f84271b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f84272c;

    public a4(com.tencent.mm.vfs.r6 r6Var, String str, String str2) {
        this.f84270a = r6Var;
        this.f84271b = str;
        this.f84272c = str2;
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onCanceled(UrlResponseInfo urlResponseInfo) {
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onFailed(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDebugUI", "onFailed: info=" + urlResponseInfo + " exception=" + cronetException, null);
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public void onSucceeded(UrlResponseInfo urlResponseInfo, Object obj) {
        com.tencent.mm.vfs.r6 r6Var = this.f84270a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDebugUI", "resume success: md5=" + this.f84271b + " filePath=" + r6Var.o() + " isMatch=" + kotlin.jvm.internal.o.b(rj.k.a(r6Var), this.f84272c), null);
    }
}
