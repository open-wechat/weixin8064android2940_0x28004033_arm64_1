package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public final class h2 implements com.tencent.mm.vfs.b7 {

    /* renamed from: a, reason: collision with root package name */
    public static final h2 f181217a = new h2();

    @Override // com.tencent.mm.vfs.b7
    public final boolean a(com.tencent.mm.vfs.r6 r6Var, String filename) {
        kotlin.jvm.internal.o.g(filename, "filename");
        return !wk5.i0.w(filename, ".", false);
    }
}
