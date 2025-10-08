package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class gv implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kv f126495a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f126496b;

    public gv(kv kvVar, com.tencent.mm.plugin.finder.extension.reddot.ra raVar) {
        this.f126495a = kvVar;
        this.f126496b = raVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kv kvVar = this.f126495a;
        kvVar.f126936g = 0L;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && fVar.f66523d != null) {
            AppCompatActivity activity = kvVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            int iC3 = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).C3();
            int integer = this.f126496b.N.getInteger(9);
            StringBuilder sb6 = new StringBuilder("preloadRedDotFeed: preload successfully.display tabType=");
            sb6.append(iC3);
            sb6.append(",extInfo tabType=");
            sb6.append(integer);
            sb6.append(", feedId=");
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", sb6.toString(), null);
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject2 != null) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).se(finderObject2, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(integer), null);
            }
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.J5).getValue()).p()).intValue();
        }
        return oh5.f0.f319900a;
    }
}
