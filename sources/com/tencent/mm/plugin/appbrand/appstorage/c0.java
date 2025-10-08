package com.tencent.mm.plugin.appbrand.appstorage;

/* loaded from: classes8.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f71749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var) {
        super(1);
        this.f71749d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String key = (String) obj;
        kotlin.jvm.internal.o.g(key, "key");
        String string = this.f71749d.f71777e.getString(key, "");
        return string == null ? "" : string;
    }
}
