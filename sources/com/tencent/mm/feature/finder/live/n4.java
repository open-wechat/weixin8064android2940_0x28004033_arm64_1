package com.tencent.mm.feature.finder.live;

import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.ad2;
import wq4.jp1;
import wq4.vq0;

/* loaded from: classes.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f62983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(String str, Continuation continuation) {
        super(1);
        this.f62982d = str;
        this.f62983e = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList list;
        ad2 ad2Var;
        jp1 jp1Var;
        LinkedList list2;
        Integer num;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("#requestAndRefreshActivityIcon errType:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(" errCode:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" feedId:");
        sb6.append(this.f62982d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        Continuation continuation = this.f62983e;
        if (fVar != null && fVar.f66520a == 0 && fVar.f66521b == 0) {
            vq0 vq0Var = (vq0) fVar.f66523d;
            int iIntValue = (vq0Var == null || (list = vq0Var.getList(1)) == null || (ad2Var = (ad2) ph5.n0.Y(list, 0)) == null || (jp1Var = (jp1) ad2Var.getCustom(1)) == null || (list2 = jp1Var.getList(33)) == null || (num = (Integer) ph5.n0.Y(list2, 0)) == null) ? 0 : num.intValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "#requestAndRefreshActivityIcon actType=" + iIntValue, null);
            vq0 vq0Var2 = (vq0) fVar.f66523d;
            continuation.resumeWith(Result.m311constructorimpl(new r1(vq0Var2 != null ? vq0Var2.getInteger(3) : 0, iIntValue)));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(new r1(0, 0)));
        }
        return oh5.f0.f319900a;
    }
}
