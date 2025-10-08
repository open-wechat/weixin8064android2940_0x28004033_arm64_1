package com.tencent.mm.plugin.fav.ui;

import android.view.View;

/* loaded from: classes13.dex */
public class m2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ View f95590a;

    /* renamed from: b */
    public final /* synthetic */ int f95591b;

    /* renamed from: c */
    public final /* synthetic */ vz1.d2 f95592c;

    /* renamed from: d */
    public final /* synthetic */ FavFilterUI f95593d;

    public m2(FavFilterUI favFilterUI, View view, int i16, vz1.d2 d2Var) {
        this.f95593d = favFilterUI;
        this.f95590a = view;
        this.f95591b = i16;
        this.f95592c = d2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f95593d.f94792p.m(this.f95590a, this.f95591b, this.f95592c);
    }
}
