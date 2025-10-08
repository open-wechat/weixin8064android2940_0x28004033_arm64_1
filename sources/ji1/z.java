package ji1;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.s0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class z implements b5.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wt.j0 f280216a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f280217b;

    public z(wt.j0 j0Var, int i16) {
        this.f280216a = j0Var;
        this.f280217b = i16;
    }

    @Override // b5.h
    public void a(b5.j jVar) {
        int i16 = this.f280217b;
        wt.j0 j0Var = this.f280216a;
        if (jVar == null) {
            m2.j("MicroMsg.FloatBallUtil", "getPrimaryColor, palette generated fail", null);
            ((s0) j0Var).a(i16);
            return;
        }
        b5.i iVar = jVar.f12534d;
        if (iVar != null) {
            ((s0) j0Var).a(iVar.f12524d);
        } else {
            m2.j("MicroMsg.FloatBallUtil", "getPrimaryColor, palette generated but swatch is null", null);
            ((s0) j0Var).a(i16);
        }
    }
}
