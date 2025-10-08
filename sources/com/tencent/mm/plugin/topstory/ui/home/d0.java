package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import wq4.kr2;

/* loaded from: classes9.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o94.y f164971d;

    /* renamed from: e */
    public final /* synthetic */ String f164972e;

    /* renamed from: f */
    public final /* synthetic */ l0 f164973f;

    public d0(l0 l0Var, o94.y yVar, String str) {
        this.f164973f = l0Var;
        this.f164971d = yVar;
        this.f164972e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        l0 l0Var = this.f164973f;
        l0Var.f165051a.getClass();
        ra raVar = new ra();
        String str = this.f164972e;
        raVar.field_tipsId = str;
        l0Var.f165051a.getClass();
        this.f164971d.a(1, str, raVar, new kr2());
        ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().I();
    }
}
