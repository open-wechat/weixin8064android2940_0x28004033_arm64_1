package k92;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.i f287825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(dm.i iVar) {
        super(1);
        this.f287825d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u uVar = u.f287826a;
        m2.j("Finder.FinderLiveSVGLoader", "invokeOnCancellation", null);
        dm.j jVar = this.f287825d.f214949f;
        dm.d dVar = jVar instanceof dm.d ? (dm.d) jVar : null;
        if (dVar != null) {
            dVar.f214920d = null;
        }
        return f0.f319900a;
    }
}
