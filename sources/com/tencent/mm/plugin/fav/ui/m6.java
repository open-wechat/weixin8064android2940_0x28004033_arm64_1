package com.tencent.mm.plugin.fav.ui;

import java.util.HashSet;

/* loaded from: classes3.dex */
public class m6 implements tw4.t6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavTagEditUI f95596d;

    public m6(FavTagEditUI favTagEditUI) {
        this.f95596d = favTagEditUI;
    }

    @Override // tw4.t6
    public void a(String str) {
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String str) {
    }

    @Override // tw4.t6
    public void f(String str) {
        FavTagEditUI favTagEditUI = this.f95596d;
        favTagEditUI.f94871h.p(str);
        com.tencent.mm.plugin.fav.ui.adapter.f fVar = favTagEditUI.f94875o;
        ((HashSet) fVar.f94935g).remove(str);
        fVar.notifyDataSetChanged();
        favTagEditUI.K6();
    }

    @Override // tw4.t6
    public void g(String str) {
    }

    @Override // tw4.t6
    public void h(String str) {
        FavTagEditUI favTagEditUI = this.f95596d;
        favTagEditUI.f94871h.d(str, true);
        com.tencent.mm.plugin.fav.ui.adapter.f fVar = favTagEditUI.f94875o;
        ((HashSet) fVar.f94935g).add(str);
        fVar.notifyDataSetChanged();
        favTagEditUI.K6();
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
