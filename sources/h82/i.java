package h82;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.i f259832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(dm.i iVar) {
        super(1);
        this.f259832d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2.j("FinderGesturesFilesManager", "#downloadCdnRes invokeOnCancellation", null);
        dm.j jVar = this.f259832d.f214949f;
        dm.d dVar = jVar instanceof dm.d ? (dm.d) jVar : null;
        if (dVar != null) {
            dVar.f214920d = null;
        }
        return f0.f319900a;
    }
}
