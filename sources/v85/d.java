package v85;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import f50.j;
import s85.n;
import s85.p0;

/* loaded from: classes13.dex */
public final class d implements j {

    /* renamed from: d */
    public final /* synthetic */ f f380247d;

    public d(f fVar) {
        this.f380247d = fVar;
    }

    @Override // f50.j
    public final void onOrientationChange(int i16) throws Resources.NotFoundException {
        f fVar = this.f380247d;
        fVar.d();
        if (fVar.f380251c != i16) {
            fVar.f380251c = i16;
            p0 p0Var = ((n) fVar.f380249a).f353931a;
            p0Var.F0();
            p0.x0(p0Var);
            m2.j("MicroMsg.VoIPMPDeviceController", "device rotate changed to " + i16, null);
        }
    }
}
