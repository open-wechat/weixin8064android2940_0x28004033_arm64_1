package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class s7 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ y7 f361234d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f361235e;

    /* renamed from: f */
    public final /* synthetic */ View f361236f;

    public s7(y7 y7Var, c75.s0 s0Var, View view) {
        this.f361234d = y7Var;
        this.f361235e = s0Var;
        this.f361236f = view;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 miniholder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(miniholder, "miniholder");
        e8 e8Var = (e8) miniholder.f20435i;
        y7 y7Var = this.f361234d;
        com.tencent.mm.sdk.platformtools.m2.j(y7Var.f361389v, "onCarouselCardClick: position=" + i16 + ", jumpId=" + e8Var.f360887d.f429607a.getJump_id(), null);
        y42.u2 u2Var = y7Var.f12662n;
        if (u2Var != null) {
            u2Var.d(this.f361235e, this.f361236f, e8Var.f360887d);
        }
    }
}
