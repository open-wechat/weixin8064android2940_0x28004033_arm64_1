package pz4;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes6.dex */
public final class p0 extends com.tencent.mm.ui.chatting.component.a implements ym.e {
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        jz.n nVar = (jz.n) bv4.n0.c(jz.n.class);
        Activity activityG = this.f186947d.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        ((iz.f) nVar).getClass();
        d05.z zVar = d05.z.f207384a;
        if (!(activityG instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((r0) zVar.a((AppCompatActivity) activityG).a(r0.class)).B3();
    }
}
