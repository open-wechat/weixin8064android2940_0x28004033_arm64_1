package hh2;

import com.tencent.mm.sdk.platformtools.m2;
import fg2.i0;
import java.util.List;
import org.json.JSONException;
import rg2.x2;
import sf2.j5;

/* loaded from: classes9.dex */
public final class x implements x2 {

    /* renamed from: a */
    public final /* synthetic */ z f261688a;

    public x(z zVar) {
        this.f261688a = zVar;
    }

    @Override // rg2.x2
    public void a(j5 whichContainer) throws JSONException {
        kotlin.jvm.internal.o.g(whichContainer, "whichContainer");
        boolean z16 = whichContainer instanceof gh2.c;
        z zVar = this.f261688a;
        if (z16 && ((gh2.c) whichContainer).f247117d.f406996d == zVar.f261693c.f270043e) {
            m2.j(zVar.f261695e, "caller.checkPlayer is me! turn on check", null);
            i0 i0Var = zVar.D;
            if (i0Var == null) {
                return;
            }
            i0Var.H(true);
            return;
        }
        m2.j(zVar.f261695e, "caller.checkPlayer isn't me! turn off check", null);
        i0 i0Var2 = zVar.D;
        if (i0Var2 == null) {
            return;
        }
        i0Var2.H(false);
    }

    @Override // rg2.x2
    public void b(long j16) {
    }

    @Override // rg2.x2
    public void c(int i16, long j16) {
    }

    @Override // rg2.x2
    public void d(int i16, List cards) {
        kotlin.jvm.internal.o.g(cards, "cards");
    }

    @Override // rg2.x2
    public void e() throws JSONException {
        z zVar = this.f261688a;
        m2.j(zVar.f261695e, "onParentScroll", null);
        i0 i0Var = zVar.D;
        if (i0Var != null) {
            i0Var.j();
        }
    }
}
