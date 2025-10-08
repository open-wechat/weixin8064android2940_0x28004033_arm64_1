package com.tencent.mm.feature.finder.live;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import qb2.nc;
import wq4.go1;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class s3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f63030a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63031b;

    public s3(kotlinx.coroutines.q qVar, v4 v4Var, String str) {
        this.f63030a = qVar;
        this.f63031b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Object next;
        oh5.f0 f0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        kotlinx.coroutines.q qVar = this.f63030a;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#getFullGameInfo client_local_cache=" + ((go1) fVar.f66523d).getBoolean(5), null);
            if (((go1) fVar.f66523d).getBoolean(5)) {
                if (((zd2.l1) nc.f334681a.i(zd2.l1.class)) != null) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_MODE_STRING_SYNC, "");
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_LAST_POST_GAME_APPID_STRING_SYNC, "");
                }
                ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
            } else {
                LinkedList list = ((go1) fVar.f66523d).getList(1);
                kotlin.jvm.internal.o.f(list, "getGame_user_info_list(...)");
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ny2 ny2Var = (ny2) next;
                    zw2 zw2Var = (zw2) ny2Var.getCustom(1);
                    boolean z16 = false;
                    if (!x8.K0(zw2Var != null ? zw2Var.getString(0) : null)) {
                        zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
                        if (kotlin.jvm.internal.o.b(zw2Var2 != null ? zw2Var2.getString(0) : null, this.f63031b)) {
                            z16 = true;
                        }
                    }
                    if (z16) {
                        break;
                    }
                }
                ny2 ny2Var2 = (ny2) next;
                if (ny2Var2 != null) {
                    ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ny2Var2));
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
                }
            }
        } else {
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
        }
        return f0Var2;
    }
}
