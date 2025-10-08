package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes6.dex */
public class z7 implements com.tencent.mm.vfs.b7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f71691a;

    public z7(b8 b8Var, String str) {
        this.f71691a = str;
    }

    @Override // com.tencent.mm.vfs.b7
    public boolean a(com.tencent.mm.vfs.r6 r6Var, String str) {
        return str.endsWith("_" + this.f71691a);
    }
}
