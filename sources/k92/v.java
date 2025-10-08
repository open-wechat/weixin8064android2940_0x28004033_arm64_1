package k92;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.y;
import com.tencent.mm.plugin.finder.live.loader.FinderProfileLiveUserPageLoader;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.d2;
import dz0.pa;
import i62.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.b0;
import ph5.d0;
import sf2.o2;
import tq4.og;
import tq4.pg;
import wq4.hu;
import wq4.jp1;
import wq4.y52;

/* loaded from: classes2.dex */
public final class v extends y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileLiveUserPageLoader f287827d;

    public v(FinderProfileLiveUserPageLoader finderProfileLiveUserPageLoader) {
        this.f287827d = finderProfileLiveUserPageLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        w wVar = new w(0, 0, "");
        this.f287827d.getClass();
        wVar.setIncrementList(null);
        wVar.setLastBuffer(null);
        return wVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, n1 scene) {
        pg respObj;
        pg respObj2;
        og reqObj;
        kotlin.jvm.internal.o.g(scene, "scene");
        hu profile = null;
        if (!(scene instanceof t0)) {
            return null;
        }
        pa paVar = (pa) n0.c(pa.class);
        FinderProfileLiveUserPageLoader finderProfileLiveUserPageLoader = this.f287827d;
        String str2 = finderProfileLiveUserPageLoader.f105813d;
        String strF = np2.c.f(finderProfileLiveUserPageLoader.getContextObj());
        t0 t0Var = (t0) scene;
        List listQ = t0Var.Q();
        ArrayList arrayList = new ArrayList(d0.q(listQ, 10));
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
        }
        ((d2) paVar).Vc(str2, strF, arrayList);
        w wVar = new w(i16, i17, str);
        com.tencent.mm.modelbase.o oVar = t0Var.f267355h;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
        wVar.setHasMore(((y52) fVar).getInteger(4) == 1);
        List listQ2 = t0Var.Q();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listQ2) {
            jp1 liveInfo = ((FinderObject) obj).getLiveInfo();
            if (!(liveInfo != null && liveInfo.getInteger(31) == 6)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            o2 o2Var = new o2((FinderObject) it5.next(), 2);
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
            FinderContact finderContact = (FinderContact) ((y52) fVar2).getCustom(5);
            o2Var.P0(finderContact != null ? b32.d.h(finderContact, null, false, 3, null) : null);
            arrayList3.add(o2Var);
        }
        wVar.setIncrementList(arrayList3);
        com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveUserPageResponse");
        wVar.setLastBuffer(((y52) fVar3).getByteString(3));
        wVar.setPullType(t0Var.f267354g);
        v0 reqResp = t0Var.getReqResp();
        Integer numValueOf = (reqResp == null || (reqObj = reqResp.getReqObj()) == null) ? null : Integer.valueOf((int) reqObj.getBufferSize());
        v0 reqResp2 = t0Var.getReqResp();
        Integer numValueOf2 = (reqResp2 == null || (respObj2 = reqResp2.getRespObj()) == null) ? null : Integer.valueOf((int) respObj2.getBufferSize());
        v0 reqResp3 = t0Var.getReqResp();
        if (reqResp3 != null && (respObj = reqResp3.getRespObj()) != null) {
            profile = respObj.getProfile();
        }
        wVar.setCgiProfile(new qp2.g(numValueOf, numValueOf2, profile));
        return wVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public n1 genLoadMoreNetScene() {
        FinderProfileLiveUserPageLoader finderProfileLiveUserPageLoader = this.f287827d;
        t0 t0Var = new t0(finderProfileLiveUserPageLoader.f105813d, finderProfileLiveUserPageLoader.f105814e, finderProfileLiveUserPageLoader.getLastBuffer(), finderProfileLiveUserPageLoader.getContextObj());
        t0Var.f267354g = 2;
        return t0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public n1 genRefreshNetScene() {
        FinderProfileLiveUserPageLoader finderProfileLiveUserPageLoader = this.f287827d;
        t0 t0Var = new t0(finderProfileLiveUserPageLoader.f105813d, finderProfileLiveUserPageLoader.f105814e, null, finderProfileLiveUserPageLoader.getContextObj());
        t0Var.f267354g = 0;
        return t0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return b0.c(5870);
    }
}
