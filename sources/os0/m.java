package os0;

import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f321957d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f321958e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(v vVar, di5.l lVar) {
        super(1);
        this.f321957d = vVar;
        this.f321958e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        MJError mJError = (MJError) obj;
        v vVar = this.f321957d;
        vVar.getClass();
        StringBuilder sb6 = new StringBuilder("beginSegmentClipping: complete ");
        sb6.append(mJError != null ? mJError.message : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MJSegmentClipBehaviorHolder", sb6.toString(), null);
        di5.l lVar = this.f321958e;
        if (lVar != null) {
            lVar.invoke(mJError);
        }
        kotlinx.coroutines.z zVar = vVar.f322057d;
        if (zVar != null) {
            ((kotlinx.coroutines.a0) zVar).T(mJError);
        }
        vVar.f322058e = true;
        return oh5.f0.f319900a;
    }
}
