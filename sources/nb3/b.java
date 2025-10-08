package nb3;

import com.tencent.mm.sdk.platformtools.m2;
import y45.v;

/* loaded from: classes12.dex */
public final class b implements v {

    /* renamed from: d */
    public final /* synthetic */ d f309637d;

    public b(d dVar) {
        this.f309637d = dVar;
    }

    @Override // y45.v
    public final void C2(boolean z16, int i16) {
        m2.j("MicroMsg.KeyboardInputChangeUIC", "onCreate: addExternalListener isKeyboardShow:" + z16 + " keyboardHeight:" + i16, null);
        d dVar = this.f309637d;
        dVar.f309640e = z16;
        if (z16) {
            dVar.I3();
        }
    }
}
