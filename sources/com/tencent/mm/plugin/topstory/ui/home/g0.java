package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.plugin.finder.extension.reddot.ra;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o94.y f164990d;

    /* renamed from: e */
    public final /* synthetic */ int f164991e;

    /* renamed from: f */
    public final /* synthetic */ String f164992f;

    /* renamed from: g */
    public final /* synthetic */ l0 f164993g;

    public g0(l0 l0Var, o94.y yVar, int i16, String str) {
        this.f164993g = l0Var;
        this.f164990d = yVar;
        this.f164991e = i16;
        this.f164992f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f164993g.f165051a.getClass();
        ra raVar = new ra();
        String str = this.f164992f;
        raVar.field_tipsId = str;
        this.f164990d.b(this.f164991e, str, raVar);
    }
}
