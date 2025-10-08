package j84;

import com.tencent.mm.sdk.platformtools.m2;
import do5.m;
import do5.n;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f278547d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(0);
        this.f278547d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVarG0;
        i iVar = this.f278547d;
        if (iVar.f278557i) {
            m2.j("MicroMsg.TingAudioFocusController", "TingAudioFocusController " + iVar.f278553e + " onResume failed for too frequent.", null);
        } else {
            do5.g gVar = (do5.g) iVar.f278552d.lock();
            if (gVar != null && (mVarG0 = ((do5.i) gVar).g0()) != null) {
                ((n) mVarG0).Z0();
            }
        }
        return f0.f319900a;
    }
}
