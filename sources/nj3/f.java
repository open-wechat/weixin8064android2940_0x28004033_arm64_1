package nj3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import di5.p;
import fj3.u;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f extends gj3.i {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f311872b;

    public f(h hVar) {
        this.f311872b = hVar;
    }

    @Override // gj3.c
    public void b(u layout) {
        o.g(layout, "layout");
        h hVar = this.f311872b;
        m2.j(hVar.f311874h, "onDrawerClose: ", null);
        l lVar = hVar.f311875i;
        if (lVar != null) {
            lVar.invoke(Boolean.FALSE);
        }
        x8.s0(hVar.d());
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a aVar = (com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a) hVar.d().c(com.tencent.mm.plugin.recordvideo.ui.editor.music.component.a.class);
        if (aVar != null) {
            aVar.c(true);
        }
    }

    @Override // gj3.c
    public void d(u layout) {
        o.g(layout, "layout");
        h hVar = this.f311872b;
        m2.j(hVar.f311874h, "onDrawerOpen: ", null);
        l lVar = hVar.f311875i;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
    }

    @Override // gj3.c
    public void f(u layout, float f16, String source) {
        o.g(layout, "layout");
        o.g(source, "source");
        h hVar = this.f311872b;
        p pVar = hVar.f311876m;
        if (pVar != null) {
            pVar.invoke(Float.valueOf(f16), source);
        }
        String str = hVar.f311874h;
    }
}
