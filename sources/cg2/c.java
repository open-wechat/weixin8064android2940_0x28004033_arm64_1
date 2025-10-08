package cg2;

import com.tencent.mm.modelbase.f;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import j42.o;
import oh5.f0;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f23651a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23652b;

    public c(long j16, String str) {
        this.f23651a = j16;
        this.f23652b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        f fVar = (f) obj;
        e.f23655b = false;
        int i16 = fVar.f66520a;
        long id6 = this.f23651a;
        if ((i16 == 0 && fVar.f66521b == 0) || o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                m2.j("NearbyEnterTargetLiveRoomChecker", "fetchTargetLiveRoomObject fetch time:" + (System.currentTimeMillis() - e.f23657d), null);
                e.f23656c.put(e.f23654a.f(id6, this.f23652b), finderObject);
            }
            e eVar = e.f23654a;
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject2 != null) {
                id6 = finderObject2.getId();
            }
            e.b(eVar, id6, (FinderObject) ((wz0) fVar.f66523d).getCustom(2));
        } else {
            e.b(e.f23654a, id6, null);
        }
        return f0.f319900a;
    }
}
