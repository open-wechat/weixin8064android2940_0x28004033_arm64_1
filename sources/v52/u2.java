package v52;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.FinderLiveRelatedLoader;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import g32.n5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wd2.d6;
import wq4.ct0;
import wq4.jx3;
import wq4.o21;

/* loaded from: classes2.dex */
public abstract class u2 extends com.tencent.mm.plugin.finder.feed.model.internal.p0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Map f378671d = new LinkedHashMap();

    /* renamed from: e */
    public final /* synthetic */ FinderLiveRelatedLoader f378672e;

    public u2(FinderLiveRelatedLoader finderLiveRelatedLoader) {
        this.f378672e = finderLiveRelatedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        rg0.j1.d().a(6479, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        rg0.j1.d().s(6479, this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj == null || !(obj instanceof com.tencent.mm.modelbase.n1)) {
            return;
        }
        this.f378671d.put(obj, callback);
        rg0.j1.d().g((com.tencent.mm.modelbase.n1) obj);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.plugin.finder.feed.model.internal.b0 b0Var = new com.tencent.mm.plugin.finder.feed.model.internal.b0();
        b0Var.setPullType(1000);
        callback.onFetchDone(b0Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.modelbase.n1 n1VarGenLoadMoreNetScene = genLoadMoreNetScene();
        FinderLiveRelatedLoader finderLiveRelatedLoader = this.f378672e;
        ct0 ct0Var = finderLiveRelatedLoader.f105851m.f422758n;
        if (ct0Var != null && ct0Var.getInteger(0) == 3) {
            ((n5) n1VarGenLoadMoreNetScene).f235594r = true;
        }
        xd2.q qVar = finderLiveRelatedLoader.f105851m;
        if (qVar.f422763s) {
            qVar.f422763s = false;
            ((n5) n1VarGenLoadMoreNetScene).T(3);
        } else {
            ((n5) n1VarGenLoadMoreNetScene).T(2);
        }
        Context context = finderLiveRelatedLoader.f105640o;
        if (context != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            d6 d6Var = (d6) zVar.a((AppCompatActivity) context).e(d6.class);
            if (d6Var != null) {
                d6Var.B3((n5) n1VarGenLoadMoreNetScene);
            }
        }
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, n1VarGenLoadMoreNetScene, callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchPreload(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.modelbase.n1 n1VarGenLoadMoreNetScene = genLoadMoreNetScene();
        FinderLiveRelatedLoader finderLiveRelatedLoader = this.f378672e;
        ct0 ct0Var = finderLiveRelatedLoader.f105851m.f422758n;
        boolean z16 = false;
        if (ct0Var != null && ct0Var.getInteger(0) == 3) {
            z16 = true;
        }
        if (z16) {
            ((n5) n1VarGenLoadMoreNetScene).f235594r = true;
        }
        n5 n5Var = (n5) n1VarGenLoadMoreNetScene;
        n5Var.T(3);
        Context context = finderLiveRelatedLoader.f105640o;
        if (context != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            d6 d6Var = (d6) zVar.a((AppCompatActivity) context).e(d6.class);
            if (d6Var != null) {
                d6Var.B3(n5Var);
            }
        }
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, n1VarGenLoadMoreNetScene, callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.modelbase.n1 n1VarGenLoadMoreNetScene = genLoadMoreNetScene();
        ct0 ct0Var = this.f378672e.f105851m.f422758n;
        boolean z16 = false;
        if (ct0Var != null && ct0Var.getInteger(0) == 3) {
            z16 = true;
        }
        if (z16) {
            ((n5) n1VarGenLoadMoreNetScene).f235594r = true;
        }
        ((n5) n1VarGenLoadMoreNetScene).T(4);
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, n1VarGenLoadMoreNetScene, callback, false, 4, null);
    }

    public abstract com.tencent.mm.modelbase.n1 genLoadMoreNetScene();

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        v2 v2Var;
        jx3 jx3Var;
        kotlin.jvm.internal.o.g(scene, "scene");
        Map map = this.f378671d;
        com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var = (com.tencent.mm.plugin.finder.feed.model.internal.n0) ((LinkedHashMap) map).get(scene);
        if (n0Var != null) {
            map.remove(scene);
            boolean z16 = scene instanceof n5;
            FinderLiveRelatedLoader finderLiveRelatedLoader = this.f378672e;
            if (z16) {
                boolean zS = (i16 == 0 && i17 == 0) ? ((n5) scene).S() : true;
                ct0 ct0Var = finderLiveRelatedLoader.f105851m.f422758n;
                if (ct0Var != null && ct0Var.getInteger(0) == 3) {
                    ct0 ct0Var2 = finderLiveRelatedLoader.f105851m.f422758n;
                    if (ct0Var2 != null) {
                        ct0Var2.set(1, null);
                    }
                    ct0 ct0Var3 = finderLiveRelatedLoader.f105851m.f422758n;
                    if (ct0Var3 != null) {
                        ct0Var3.set(0, 0);
                    }
                }
                n5 n5Var = (n5) scene;
                v2Var = new v2(n5Var.f235590n, i16, i17, str, n5Var.f235594r);
                LinkedList<FinderObject> linkedListQ = n5Var.Q();
                ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListQ, 10));
                for (FinderObject finderObject : linkedListQ) {
                    b32.g.m(b32.h.f11556a, finderObject.getContact(), false, 2, null);
                    cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 16384), cl2.j.f24700l);
                    xd2.m mVar = new xd2.m(finderObject);
                    jx3 jx3Var2 = mVar.f422690d.V;
                    String string = jx3Var2 != null ? jx3Var2.getString(3) : null;
                    if ((string == null || string.length() == 0) && (jx3Var = mVar.f422690d.V) != null) {
                        yc2.m1 m1Var = yc2.m1.f434097d;
                        jx3Var.set(3, "temp_2");
                    }
                    arrayList.add(mVar);
                }
                v2Var.setIncrementList(arrayList);
                v2Var.setPullType(n5Var.f235591o);
                com.tencent.mm.modelbase.o oVar = n5Var.f235586g;
                if (oVar == null) {
                    kotlin.jvm.internal.o.o("rr");
                    throw null;
                }
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
                v2Var.setLastBuffer(((o21) fVar).getByteString(2));
                v2Var.setHasMore(zS);
                HashMap map2 = xd2.n.f422703n;
                if (oVar == null) {
                    kotlin.jvm.internal.o.o("rr");
                    throw null;
                }
                com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveRelatedListResponse");
                xd2.n.f422704o = ((o21) fVar2).getInteger(5) * 1000;
                String tag = getTAG();
                StringBuilder sb6 = new StringBuilder("incrementList size: ");
                List incrementList = v2Var.getIncrementList();
                sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
                sb6.append(",refresh_interval:");
                sb6.append(xd2.n.f422704o);
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
            } else {
                v2Var = null;
            }
            if (v2Var != null) {
                n0Var.onFetchDone(v2Var);
                return;
            }
            di5.l lVar = finderLiveRelatedLoader.f105845d;
            if (lVar != null) {
                lVar.invoke(null);
            }
        }
    }
}
