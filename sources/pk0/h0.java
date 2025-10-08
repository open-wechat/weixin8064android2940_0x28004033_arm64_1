package pk0;

import com.tencent.mm.plugin.magicbrush.t4;
import com.tencent.mm.plugin.magicbrush.x4;
import com.tencent.mm.sdk.platformtools.m2;
import s65.a1;

/* loaded from: classes8.dex */
public final class h0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f327883a;

    public h0(j0 j0Var) {
        this.f327883a = j0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        j0 j0Var = this.f327883a;
        m2.j(j0Var.O(), "onEnterForeground", null);
        j0Var.S();
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        j0 j0Var = this.f327883a;
        m2.j(j0Var.O(), "onExitForeground", null);
        k23.f fVar = j0Var.f327896s;
        if (fVar != null) {
            a1.f(new t4((x4) fVar));
        } else {
            kotlin.jvm.internal.o.o("autoPauseExt");
            throw null;
        }
    }
}
