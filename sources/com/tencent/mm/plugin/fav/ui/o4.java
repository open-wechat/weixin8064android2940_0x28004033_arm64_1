package com.tencent.mm.plugin.fav.ui;

import android.view.View;

/* loaded from: classes13.dex */
public class o4 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f95627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f95628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ vz1.d2 f95629c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavSearchUI f95630d;

    public o4(FavSearchUI favSearchUI, View view, int i16, vz1.d2 d2Var) {
        this.f95630d = favSearchUI;
        this.f95627a = view;
        this.f95628b = i16;
        this.f95629c = d2Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        this.f95630d.f94855o.m(this.f95627a, this.f95628b, this.f95629c);
    }
}
