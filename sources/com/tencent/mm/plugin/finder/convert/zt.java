package com.tencent.mm.plugin.finder.convert;

import java.util.LinkedList;
import wq4.ho2;
import wq4.o41;
import wq4.u06;

/* loaded from: classes2.dex */
public final class zt extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f99429d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.kr f99430e;

    /* renamed from: f */
    public final /* synthetic */ FinderStreamCardAlbumConvert$fetchContent$loader$1 f99431f;

    /* renamed from: g */
    public final /* synthetic */ tu f99432g;

    /* renamed from: h */
    public final /* synthetic */ u06 f99433h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f99434i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt(boolean z16, com.tencent.mm.plugin.finder.feed.kr krVar, FinderStreamCardAlbumConvert$fetchContent$loader$1 finderStreamCardAlbumConvert$fetchContent$loader$1, tu tuVar, u06 u06Var, di5.l lVar) {
        super(1);
        this.f99429d = z16;
        this.f99430e = krVar;
        this.f99431f = finderStreamCardAlbumConvert$fetchContent$loader$1;
        this.f99432g = tuVar;
        this.f99433h = u06Var;
        this.f99434i = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o41 o41Var;
        LinkedList list;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("[fetchContent#execute] isRefresh=");
        boolean z16 = this.f99429d;
        sb6.append(z16);
        sb6.append(' ');
        com.tencent.mm.plugin.finder.feed.kr krVar = this.f99430e;
        sb6.append(i32.j.a(krVar.f101352d));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderStreamCardAlbumConvert", sb6.toString(), null);
        FinderStreamCardAlbumConvert$fetchContent$loader$1 finderStreamCardAlbumConvert$fetchContent$loader$1 = this.f99431f;
        if (z16) {
            ho2 ho2Var = (ho2) krVar.f101352d.getCustom(22);
            finderStreamCardAlbumConvert$fetchContent$loader$1.f101559q = ho2Var != null ? (o41) ho2Var.getCustom(2) : null;
        } else {
            ho2 ho2Var2 = (ho2) krVar.f101352d.getCustom(20);
            finderStreamCardAlbumConvert$fetchContent$loader$1.f101559q = ho2Var2 != null ? (o41) ho2Var2.getCustom(2) : null;
        }
        tu tuVar = this.f99432g;
        if (((Boolean) ((oh5.n) tuVar.f98939i).getValue()).booleanValue()) {
            finderStreamCardAlbumConvert$fetchContent$loader$1.setPreload(tuVar.f98942o);
        }
        u06 u06Var = this.f99433h;
        if (u06Var != null && (o41Var = finderStreamCardAlbumConvert$fetchContent$loader$1.f101559q) != null && (list = o41Var.getList(22)) != null) {
            list.add(u06Var);
        }
        finderStreamCardAlbumConvert$fetchContent$loader$1.f101563u = new yt(task, this.f99430e, this.f99429d, this.f99432g, this.f99434i);
        finderStreamCardAlbumConvert$fetchContent$loader$1.requestRefresh();
        return oh5.f0.f319900a;
    }
}
