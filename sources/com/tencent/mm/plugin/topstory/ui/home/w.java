package com.tencent.mm.plugin.topstory.ui.home;

import wq4.kr2;

/* loaded from: classes9.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.a f165111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o94.y f165112e;

    public w(j jVar, com.tencent.mm.plugin.finder.extension.reddot.a aVar, o94.y yVar) {
        this.f165111d = aVar;
        this.f165112e = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = this.f165111d;
        kr2 kr2Var = aVar.f99558b;
        this.f165112e.b(aVar.f99557a ? kr2Var != null ? kr2Var.f403373e : 0 : 0, "", aVar.f99559c);
    }
}
