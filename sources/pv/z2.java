package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.pigeon.biz_base.BizFinderLiveStats;
import kotlin.Result;
import wq4.jp1;
import wq4.wz0;

/* loaded from: classes.dex */
public final class z2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ di5.l f331044a;

    /* renamed from: b */
    public final /* synthetic */ FlutterBizPlugin f331045b;

    public z2(di5.l lVar, FlutterBizPlugin flutterBizPlugin) {
        this.f331044a = lVar;
        this.f331045b = flutterBizPlugin;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        int i16 = fVar.f66520a;
        di5.l lVar = this.f331044a;
        if (i16 != 0 || fVar.f66521b != 0 || finderObject == null || finderObject.getLiveInfo() == null) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new BizFinderLiveStats(null, null, null, null, -1L, null, 47, null))));
            com.tencent.mm.sdk.platformtools.m2.s(this.f331045b.f62144d, "[requestFinderLiveStats] error " + fVar.f66520a + ", " + fVar.f66521b + '}', null);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            Long lValueOf = Long.valueOf(finderObject.getId());
            jp1 liveInfo = finderObject.getLiveInfo();
            kotlin.jvm.internal.o.d(liveInfo);
            Long lValueOf2 = Long.valueOf(liveInfo.getLong(0));
            String username = finderObject.getUsername();
            kotlin.jvm.internal.o.d(finderObject.getLiveInfo());
            Long lValueOf3 = Long.valueOf(r2.getInteger(1));
            kotlin.jvm.internal.o.d(finderObject.getLiveInfo());
            Long lValueOf4 = Long.valueOf(r2.getInteger(2));
            jp1 liveInfo2 = finderObject.getLiveInfo();
            kotlin.jvm.internal.o.d(liveInfo2);
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new BizFinderLiveStats(lValueOf, lValueOf2, username, lValueOf3, lValueOf4, Boolean.valueOf(liveInfo2.getBoolean(78))))));
        }
        return oh5.f0.f319900a;
    }
}
