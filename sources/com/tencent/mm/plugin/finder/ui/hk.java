package com.tencent.mm.plugin.finder.ui;

import java.util.HashSet;

/* loaded from: classes6.dex */
public final class hk implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashSet f121653a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o32.g f121654b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f121655c;

    public hk(HashSet hashSet, o32.g gVar, c75.s0 s0Var) {
        this.f121653a = hashSet;
        this.f121654b = gVar;
        this.f121655c = s0Var;
    }

    @Override // tw4.d1
    public final void a(int i16, int i17) {
        c75.s0 s0Var = this.f121655c;
        o32.g gVar = this.f121654b;
        HashSet hashSet = this.f121653a;
        if (i17 == -1) {
            hashSet.remove(gVar.f316324d);
            com.tencent.mm.sdk.platformtools.r4.M("finder_debug_settings_fav").putStringSet("fav_1", hashSet);
            tw4.u7.makeText(s0Var.f20431e, "\u5df2\u53d6\u6d88\u6536\u85cf", 0).show();
        } else {
            if (i17 != 1) {
                return;
            }
            hashSet.add(gVar.f316324d);
            com.tencent.mm.sdk.platformtools.r4.M("finder_debug_settings_fav").putStringSet("fav_1", hashSet);
            tw4.u7.makeText(s0Var.f20431e, "\u5df2\u6536\u85cf", 0).show();
        }
    }
}
