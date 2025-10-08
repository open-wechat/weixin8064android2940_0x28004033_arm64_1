package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes9.dex */
public final class r implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f124869a;

    public r(s sVar) {
        this.f124869a = sVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        int i16;
        FinderObject finderObject;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        s sVar = this.f124869a;
        if (sVar.f124968i) {
            String tag = sVar.getTag();
            StringBuilder sb6 = new StringBuilder("[checkFeedValid] errType=");
            sb6.append(fVar.f66520a);
            sb6.append(" errCode=");
            sb6.append(fVar.f66521b);
            sb6.append(" requestId=");
            FinderObject finderObject2 = sVar.f124965f;
            sb6.append(finderObject2.getId());
            sb6.append(" mResetBusiBufListener:");
            sb6.append(sVar.f124967h);
            sb6.append(' ');
            com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
            if ((fVar.f66520a == 0 && fVar.f66521b == 0) || (i16 = fVar.f66521b) == -4012) {
                s.f124963o.put(Long.valueOf(finderObject2.getId()), Boolean.TRUE);
                kotlin.jvm.internal.o.g(finderObject2, "finderObject");
                int iE = nt0.kc.e();
                e64.t tVar = sVar.f124966g;
                boolean z16 = iE >= tVar.f219341g + finderObject2.getUrlValidDuration();
                com.tencent.mm.sdk.platformtools.m2.j(sVar.getTag(), "[isReplaceFinderObject] result=" + z16 + " feedId=" + ah0.v.t(finderObject2.getId()) + " statusCreateTime=" + tVar.f219341g + " urlValidDuration=" + finderObject2.getUrlValidDuration() + " current=" + nt0.kc.e(), null);
                if ((z16 || sVar.f124967h != null) && (finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
                    finderObject2.parseFrom(finderObject.toByteArray());
                    ah0.v.V(new q(sVar));
                }
            } else if (i16 == -4011 || i16 == -4033 || i16 == -4036) {
                s.f124963o.put(Long.valueOf(finderObject2.getId()), Boolean.FALSE);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TEXT_STATUS_FEED_INVALID_WORDING_STRING, fVar.f66522c);
            }
            sVar.m(sVar.n());
            sVar.f124968i = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(sVar.getTag(), "[checkFeedValid]: skip", null);
        }
        return oh5.f0.f319900a;
    }
}
