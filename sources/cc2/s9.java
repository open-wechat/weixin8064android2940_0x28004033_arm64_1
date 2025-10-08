package cc2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.HashMap;
import pp2.qa;
import wq4.jp1;

/* loaded from: classes.dex */
public final class s9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(p8 p8Var) {
        super(1);
        this.f22638d = p8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jp1 liveInfo;
        if (((Boolean) obj).booleanValue()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.f434445p, null, null, null, null, null, false, 126, null);
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.r1 r1Var = yc2.r1.f434449q;
            HashMap map = new HashMap();
            map.put("share_scene", String.valueOf(md2.k4.f304092a.d1()));
            p8 p8Var = this.f22638d;
            FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            map.put("liveid", ah0.v.t((finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0)));
            FinderObject finderObject2 = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            map.put("feedid", ah0.v.t(finderObject2 != null ? finderObject2.getId() : 0L));
            qa.w4(qaVar, r1Var, map, null, null, null, null, false, 124, null);
        }
        return oh5.f0.f319900a;
    }
}
