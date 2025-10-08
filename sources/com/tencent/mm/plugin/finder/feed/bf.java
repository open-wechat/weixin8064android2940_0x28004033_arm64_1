package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FeedData;
import java.util.List;

/* loaded from: classes3.dex */
public final class bf implements wa2.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jf f100521a;

    public bf(jf jfVar) {
        this.f100521a = jfVar;
    }

    @Override // wa2.k0
    public String D(int i16) {
        String str = (String) this.f100521a.f101204f.get(Integer.valueOf(i16));
        return str == null ? "" : str;
    }

    @Override // wa2.k0
    public int F() {
        return this.f100521a.G;
    }

    @Override // wa2.k0
    public boolean H() {
        return this.f100521a.f101210l;
    }

    @Override // wa2.k0
    public int a() {
        return this.f100521a.I;
    }

    @Override // wa2.k0
    public void b(di5.l callback) {
        FeedData feedData;
        kotlin.jvm.internal.o.g(callback, "callback");
        jf jfVar = this.f100521a;
        String userName = jfVar.f101221w;
        if (!(userName.length() > 0)) {
            userName = null;
        }
        if (userName == null && ((feedData = jfVar.f101206h) == null || (userName = feedData.getUserName()) == null)) {
            userName = "";
        }
        b32.s1 s1VarB = b32.h.f11556a.b(userName);
        if (s1VarB != null) {
            md2.k4.f304092a.Z(s1VarB.I0(), new af(callback));
        }
    }

    @Override // wa2.k0
    public List g() {
        List list = this.f100521a.f101222x;
        kotlin.jvm.internal.o.f(list, "access$getAnchorPkUserList$p(...)");
        return list;
    }

    @Override // wa2.k0
    public int i() {
        return this.f100521a.H;
    }

    @Override // wa2.k0
    public List j() {
        List list = this.f100521a.f101223y;
        kotlin.jvm.internal.o.f(list, "access$getAudienceUserList$p(...)");
        return list;
    }

    @Override // wa2.k0
    public String o() {
        return this.f100521a.f101220v;
    }

    @Override // wa2.k0
    public String q() {
        return this.f100521a.f101221w;
    }

    @Override // wa2.k0
    public int x() {
        return 0;
    }
}
