package com.tencent.mm.plugin.webview.stub;

import com.tencent.mm.sdk.platformtools.f8;
import rg0.j1;

/* loaded from: classes9.dex */
public class x extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f173526h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(s sVar, long j16, String str, String str2) {
        super(j16, str);
        this.f173526h = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        if (j1.a()) {
            return ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(this.f173526h);
        }
        return null;
    }
}
