package o73;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        l lVar = l.f317168a;
        l.f317172e = true;
        m2.j("MicroMsg.MMFGWrapper", "ON_PROCESS_ENTER_EXPLICIT_BACKGROUND", null);
        l.f317168a.c();
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        l lVar = l.f317168a;
        l.f317172e = false;
        m2.j("MicroMsg.MMFGWrapper", "ON_PROCESS_EXIT_EXPLICIT_BACKGROUND", null);
    }
}
