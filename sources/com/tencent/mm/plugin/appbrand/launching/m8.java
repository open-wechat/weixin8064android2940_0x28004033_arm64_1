package com.tencent.mm.plugin.appbrand.launching;

import java.util.List;

/* loaded from: classes8.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f79909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f79910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(n8 n8Var, List list) {
        super(2);
        this.f79909d = n8Var;
        this.f79910e = list;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        StringBuilder sb6 = new StringBuilder("emitParallelPkgDownloadTasks appId:");
        n8 n8Var = this.f79909d;
        sb6.append(n8Var.f79934d);
        sb6.append(", versionType:");
        sb6.append(n8Var.f79935e);
        sb6.append(", moduleNames:");
        sb6.append(this.f79910e);
        sb6.append(", get error(");
        sb6.append(iIntValue);
        sb6.append(' ');
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(')');
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
