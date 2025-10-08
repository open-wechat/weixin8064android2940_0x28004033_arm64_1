package y42;

import com.tencent.mm.plugin.finder.viewmodel.component.ki;

/* loaded from: classes2.dex */
public final class w1 implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ki f429726d;

    public w1(ki kiVar) {
        this.f429726d = kiVar;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "onDrawerDetach", null);
        this.f429726d.F3(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "onDrawerOpen open: " + z16 + ", begin:" + z17, null);
    }

    @Override // w65.d
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "onDrawerPeek", null);
    }

    @Override // w65.d
    public void f() {
        t2.c(t2.f429717a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "onDrawerExpand", null);
    }
}
