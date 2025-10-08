package com.tencent.mm.plugin.finder.highlight;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class o implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f105622d;

    public o(s sVar) {
        this.f105622d = sVar;
    }

    @Override // w65.d
    public void a(float f16) {
        Iterator it = this.f105622d.f105633i.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).a(f16);
        }
    }

    @Override // w65.d
    public void b() {
        m2.j("Finder.FinderLiveHighlightDrawerUIC", "onDrawerDetach", null);
        Iterator it = this.f105622d.f105633i.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).b();
        }
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        s sVar = this.f105622d;
        if (!z16) {
            m2.j("Finder.FinderLiveHighlightDrawerUIC", "remove highlight progress listener to drawer, on close drawer", null);
            sVar.B3();
            sVar.f105630f.f105615b = null;
        }
        m2.j("Finder.FinderLiveHighlightDrawerUIC", "onDrawerOpen, isOpen: " + z16, null);
        Iterator it = sVar.f105633i.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(z16, z17, i16);
        }
    }

    @Override // w65.d
    public void d() {
        Iterator it = this.f105622d.f105633i.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).d();
        }
    }

    @Override // w65.d
    public void f() {
        Iterator it = this.f105622d.f105633i.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).f();
        }
    }
}
