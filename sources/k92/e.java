package k92;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.i f287812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(dm.i iVar) {
        super(1);
        this.f287812d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f fVar = f.f287813a;
        m2.j("Finder.FinderInteractiveGiftLoader", "invokeOnCancellation", null);
        dm.j jVar = this.f287812d.f214949f;
        dm.d dVar = jVar instanceof dm.d ? (dm.d) jVar : null;
        if (dVar != null) {
            dVar.f214920d = null;
        }
        return f0.f319900a;
    }
}
