package com.tencent.mm.feature.finder.live;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;
import wq4.wz0;

/* loaded from: classes.dex */
public final class r3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f63018a;

    public r3(di5.q qVar) {
        this.f63018a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jp1 liveInfo;
        jp1 liveInfo2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("getFinderLivePreviewUrl errCode:");
        sb6.append(fVar.f66521b);
        sb6.append(" errType:");
        sb6.append(fVar.f66520a);
        sb6.append(" url:");
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        String string = null;
        sb6.append((finderObject == null || (liveInfo2 = finderObject.getLiveInfo()) == null) ? null : liveInfo2.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        int i16 = fVar.f66520a;
        di5.q qVar = this.f63018a;
        if (i16 == 0 && fVar.f66521b == 0) {
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject2 != null && (liveInfo = finderObject2.getLiveInfo()) != null) {
                string = liveInfo.getString(3);
            }
            qVar.invoke(string, fVar.f66522c, Integer.valueOf(fVar.f66521b));
        } else {
            qVar.invoke("", fVar.f66522c, -1);
        }
        return oh5.f0.f319900a;
    }
}
