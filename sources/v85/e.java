package v85;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import s85.n;
import s85.p0;

/* loaded from: classes13.dex */
public final class e extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ f f380248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f380248d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f fVar = this.f380248d;
        if (zBooleanValue != fVar.f380252d) {
            fVar.f380252d = zBooleanValue;
            p0 p0Var = ((n) fVar.f380249a).f353931a;
            p0Var.F0();
            p0Var.I0();
            p0.x0(p0Var);
            m2.j("MicroMsg.VoIPMPDeviceController", "system rotation lock changed to " + zBooleanValue, null);
        }
        return f0.f319900a;
    }
}
