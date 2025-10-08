package com.tencent.mm.plugin.finder.feed;

import java.util.LinkedList;
import wq4.ad2;
import wq4.vq0;

/* loaded from: classes.dex */
public final class ag extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ bg f100394d;

    /* renamed from: e */
    public final /* synthetic */ long f100395e;

    /* renamed from: f */
    public final /* synthetic */ String f100396f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(bg bgVar, long j16, String str) {
        super(1);
        this.f100394d = bgVar;
        this.f100395e = j16;
        this.f100396f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        vq0 vq0Var;
        LinkedList<ad2> list;
        vq0 vq0Var2;
        LinkedList list2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        bg bgVar = this.f100394d;
        String str = bgVar.f100522d;
        StringBuilder sb6 = new StringBuilder("tryFetchPreloadInfo errType:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(" errCode:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(" feedId:");
        sb6.append(ah0.v.t(this.f100395e));
        sb6.append(" nonceId:");
        sb6.append(this.f100396f);
        sb6.append(" result:");
        sb6.append((fVar == null || (vq0Var2 = (vq0) fVar.f66523d) == null || (list2 = vq0Var2.getList(1)) == null) ? null : Integer.valueOf(list2.size()));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (fVar != null && fVar.f66520a == 0) {
            if ((fVar != null && fVar.f66521b == 0) && fVar != null && (vq0Var = (vq0) fVar.f66523d) != null && (list = vq0Var.getList(1)) != null) {
                for (ad2 ad2Var : list) {
                    long j16 = ad2Var != null ? ad2Var.getLong(0) : 0L;
                    kotlin.jvm.internal.o.d(ad2Var);
                    bg.B3(bgVar, j16, ad2Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
