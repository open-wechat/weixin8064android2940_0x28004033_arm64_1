package j84;

import com.tencent.mm.sdk.platformtools.m2;
import do5.m;
import do5.n;
import kotlin.jvm.internal.q;
import oh5.f0;
import urgen.ur_2BA9.UR_C8FE;

/* loaded from: classes9.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f278542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i iVar) {
        super(0);
        this.f278542d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVarG0;
        i iVar = this.f278542d;
        if (iVar.f278557i) {
            do5.g gVar = (do5.g) iVar.f278552d.lock();
            if (gVar != null && (mVarG0 = ((do5.i) gVar).g0()) != null) {
                UR_C8FE.UR_9D26(((n) mVarG0).getCppPointer());
            }
        } else {
            m2.j("MicroMsg.TingAudioFocusController", "TingAudioFocusController " + iVar.f278553e + " onPause failed for too frequent.", null);
        }
        return f0.f319900a;
    }
}
