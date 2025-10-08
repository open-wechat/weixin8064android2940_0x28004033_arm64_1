package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes10.dex */
public final class i2 implements com.tencent.mm.vfs.t6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l2 f181247a;

    public i2(l2 l2Var) {
        this.f181247a = l2Var;
    }

    @Override // com.tencent.mm.vfs.t6
    public final boolean accept(com.tencent.mm.vfs.r6 pathname) {
        kotlin.jvm.internal.o.g(pathname, "pathname");
        if (pathname.f199852d.f199965f.isEmpty() ? false : pathname.getName().startsWith(".")) {
            return false;
        }
        return (this.f181247a.f181315r && pathname.w()) ? false : true;
    }
}
