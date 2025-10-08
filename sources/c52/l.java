package c52;

import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import oh5.f0;

/* loaded from: classes2.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f19645a;

    public l(long j16) {
        this.f19645a = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("Finder.NoInterestedLogic", "[CgiFinderFeedBack] errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66521b == 0 && fVar.f66520a == 0) {
            t.f214868a.b(this.f19645a);
        }
        return f0.f319900a;
    }
}
