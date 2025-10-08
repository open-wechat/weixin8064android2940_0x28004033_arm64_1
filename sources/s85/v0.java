package s85;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes13.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final v0 f354007d = new v0();

    public v0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        p0 p0VarL = s1.f353982d.l();
        p0VarL.getClass();
        if (oj.Q()) {
            v85.f fVar = p0VarL.f353956p;
            if (!fVar.f380252d) {
                fVar.d();
                int iC = 360 - fVar.c();
                if (fVar.f380251c != iC) {
                    fVar.f380251c = iC;
                    p0 p0Var = ((n) fVar.f380249a).f353931a;
                    p0Var.F0();
                    p0.x0(p0Var);
                    m2.j("MicroMsg.VoIPMPDeviceController", "device rotate changed to " + iC, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
