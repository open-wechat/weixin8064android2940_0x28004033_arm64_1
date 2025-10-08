package a43;

import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalCallbackData;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.jp1;
import wq4.wz0;

/* loaded from: classes12.dex */
public final class u implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v f965a;

    /* renamed from: b */
    public final /* synthetic */ i f966b;

    public u(v vVar, i iVar) {
        this.f965a = vVar;
        this.f966b = iVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jp1 liveInfo;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        v vVar = this.f965a;
        vVar.f973g = false;
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        int i16 = fVar.f66520a;
        int i17 = vVar.f968b;
        i iVar = this.f966b;
        if (i16 != 0 || fVar.f66521b != 0 || finderObject == null || finderObject.getLiveInfo() == null) {
            m2.e("MicroMsg.MBFinderLivePlayerItem", "GetFinderFeedComment failed, playId: " + i17, null);
            ((o33.a) iVar).a(1, "getCommentSceneFinderLivePage cgi failed, playId: " + i17);
        } else {
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) {
                ((o33.a) iVar).a(1, "not feedObject, no liveInfo");
            } else if (liveInfo.getBoolean(78)) {
                m2.s("MicroMsg.MBFinderLivePlayerItem", "disable auto play, playId: " + i17, null);
                ((o33.a) iVar).a(2, "disable AutoPlay");
            } else if (vVar.f972f) {
                m2.j("MicroMsg.MBFinderLivePlayerItem", "startPlay, playId: " + i17, null);
                xh0.w.t(vVar.f971e, liveInfo, null, 2, null);
                com.tencent.mm.ipcinvoker.r rVar = ((o33.a) iVar).f316327a;
                if (rVar != null) {
                    rVar.a(new IPCMBExternalCallbackData(0, ""));
                }
            } else {
                ((o33.a) iVar).a(1, "not playing when requesting back");
            }
        }
        return f0.f319900a;
    }
}
