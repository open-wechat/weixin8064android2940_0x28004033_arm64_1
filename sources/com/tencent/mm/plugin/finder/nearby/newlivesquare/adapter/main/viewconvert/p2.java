package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.ad2;
import wq4.jp1;
import wq4.vq0;

/* loaded from: classes2.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f114935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f114936e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(String str, Continuation continuation) {
        super(1);
        this.f114935d = str;
        this.f114936e = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList list;
        ad2 ad2Var;
        jp1 jp1Var;
        LinkedList list2;
        ad2 ad2Var2;
        jp1 jp1Var2;
        LinkedList list3;
        ad2 ad2Var3;
        jp1 jp1Var3;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("#requestAndRefreshActivityIcon errType:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(" errCode:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" feedId:");
        sb6.append(this.f114935d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", sb6.toString(), null);
        Continuation continuation = this.f114936e;
        if (fVar != null && fVar.f66520a == 0 && fVar.f66521b == 0) {
            vq0 vq0Var = (vq0) fVar.f66523d;
            int integer = (vq0Var == null || (list3 = vq0Var.getList(1)) == null || (ad2Var3 = (ad2) ph5.n0.Y(list3, 0)) == null || (jp1Var3 = (jp1) ad2Var3.getCustom(1)) == null) ? 0 : jp1Var3.getInteger(10);
            vq0 vq0Var2 = (vq0) fVar.f66523d;
            boolean z16 = ((vq0Var2 == null || (list2 = vq0Var2.getList(1)) == null || (ad2Var2 = (ad2) ph5.n0.Y(list2, 0)) == null || (jp1Var2 = (jp1) ad2Var2.getCustom(1)) == null) ? 1 : jp1Var2.getInteger(2)) == 1;
            StringBuilder sb7 = new StringBuilder("#requestAndRefreshActivityIcon participantCount=");
            sb7.append(integer);
            sb7.append(", liveStatus=");
            vq0 vq0Var3 = (vq0) fVar.f66523d;
            sb7.append((vq0Var3 == null || (list = vq0Var3.getList(1)) == null || (ad2Var = (ad2) ph5.n0.Y(list, 0)) == null || (jp1Var = (jp1) ad2Var.getCustom(1)) == null) ? null : Integer.valueOf(jp1Var.getInteger(2)));
            sb7.append(" interval=");
            vq0 vq0Var4 = (vq0) fVar.f66523d;
            sb7.append(vq0Var4 != null ? Integer.valueOf(vq0Var4.getInteger(3)) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", sb7.toString(), null);
            vq0 vq0Var5 = (vq0) fVar.f66523d;
            continuation.resumeWith(Result.m311constructorimpl(new c2(true, vq0Var5 != null ? vq0Var5.getInteger(3) : 0, integer, z16)));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(new c2(false, 0, 0, true)));
        }
        return oh5.f0.f319900a;
    }
}
