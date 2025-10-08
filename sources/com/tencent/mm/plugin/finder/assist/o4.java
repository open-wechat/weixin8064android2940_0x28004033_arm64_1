package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes2.dex */
public final class o4 extends tf2.m0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f96959c;

    public o4(String str) {
        this.f96959c = str;
    }

    @Override // tf2.m0
    public boolean b(long j16, int i16) {
        com.tencent.mm.plugin.lite.s sVar = this.f364226a;
        String url = this.f96959c;
        kotlin.jvm.internal.o.g(url, "url");
        int i17 = url.length() == 0 ? -1 : 0;
        if (sVar != null) {
            sVar.c(j16, i16, "{\"errCode\": " + i17 + ",\"audioUrl\": \"" + url + "\"}");
        }
        return false;
    }
}
