package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes6.dex */
public class a8 implements com.tencent.mm.vfs.b7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f71063a;

    public a8(b8 b8Var, String str) {
        this.f71063a = str;
    }

    @Override // com.tencent.mm.vfs.b7
    public boolean a(com.tencent.mm.vfs.r6 r6Var, String str) {
        return str.endsWith("_" + this.f71063a);
    }
}
