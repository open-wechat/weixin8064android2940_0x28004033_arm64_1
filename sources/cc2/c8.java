package cc2;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.HashMap;
import pp2.qa;
import wq4.jp1;

/* loaded from: classes.dex */
public final class c8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e8 f22141e;

    public c8(p8 p8Var, e8 e8Var) {
        this.f22140d = p8Var;
        this.f22141e = e8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        jp1 liveInfo;
        qo4.w1 w1Var;
        b8 b8Var = new b8(this.f22141e);
        p8 p8Var = this.f22140d;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
        if (finderObject != null) {
            e8 e8Var = p8Var.f22525f;
            if (e8Var != null && (w1Var = e8Var.f22210k) != null) {
                kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
                ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((tw4.h4) menuItem, new w9(p8Var, b8Var, finderObject, menuItem));
            }
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, yc2.q1.f434304o, null, null, null, null, null, false, 126, null);
            bv4.m mVarC2 = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.q1 q1Var = yc2.q1.f434306p;
            HashMap map = new HashMap();
            map.put("share_scene", String.valueOf(md2.k4.f304092a.d1()));
            FinderObject finderObject2 = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            map.put("liveid", ah0.v.t((finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0)));
            FinderObject finderObject3 = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            map.put("feedid", ah0.v.t(finderObject3 != null ? finderObject3.getId() : 0L));
            qa.j5(qaVar, q1Var, map, null, null, null, null, false, 124, null);
        }
    }
}
