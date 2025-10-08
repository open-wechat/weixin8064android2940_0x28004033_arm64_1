package fj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f229707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar) {
        super(0);
        this.f229707d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        f fVar = this.f229707d;
        wi2.m mVar = fVar.f229719i;
        if (mVar != null && (i16 = fVar.f229717g) == mVar.a()) {
            m2.j("FMTPScheduler", "onPreloadStart " + i16, null);
            Iterator it = mVar.b(mVar.a()).iterator();
            while (it.hasNext()) {
                dj2.g gVar = ((dj2.h) it.next()).f211922d;
                if (gVar != null) {
                    ((f) gVar).z0("FMTPScheduler.onPreloadStart." + mVar.a());
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
