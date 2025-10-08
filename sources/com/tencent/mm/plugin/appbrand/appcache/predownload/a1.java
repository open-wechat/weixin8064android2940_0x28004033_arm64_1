package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class a1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f71345a;

    public a1(b1 b1Var) {
        this.f71345a = b1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        try {
            b1.b(this.f71345a, (String) obj);
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.PredownloadXmlProcessor", e16, "process pbBase64", new Object[0]);
            return null;
        }
    }
}
