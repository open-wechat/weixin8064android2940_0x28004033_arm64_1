package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.plugin.finder.extension.reddot.ra;

/* loaded from: classes9.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o94.y f164956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f164958f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l0 f164959g;

    public c0(l0 l0Var, o94.y yVar, int i16, String str) {
        this.f164959g = l0Var;
        this.f164956d = yVar;
        this.f164957e = i16;
        this.f164958f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f164959g.f165051a.getClass();
        ra raVar = new ra();
        String str = this.f164958f;
        raVar.field_tipsId = str;
        this.f164956d.b(this.f164957e, str, raVar);
    }
}
