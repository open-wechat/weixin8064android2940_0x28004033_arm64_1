package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class d2 implements kj4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f171786a;

    public d2(c3 c3Var) {
        this.f171786a = c3Var;
    }

    @Override // kj4.a
    public boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            return false;
        }
        m6 m6Var = z8.f181549a;
        return ue.a0.d(url, "weixin://recommend_update/");
    }

    @Override // kj4.a
    public boolean e(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 24L, 1L, true);
        c3.d1(this.f171786a, 2);
        return true;
    }
}
