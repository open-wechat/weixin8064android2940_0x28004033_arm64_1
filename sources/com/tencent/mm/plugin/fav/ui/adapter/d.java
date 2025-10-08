package com.tencent.mm.plugin.fav.ui.adapter;

import a12.y;

/* loaded from: classes3.dex */
public class d implements y {

    /* renamed from: a */
    public final /* synthetic */ e f94929a;

    /* renamed from: b */
    public final /* synthetic */ f f94930b;

    public d(f fVar, e eVar) {
        this.f94930b = fVar;
        this.f94929a = eVar;
    }

    @Override // a12.y
    public void a(String str, String str2) {
        this.f94929a.f94931a.v(str, str2);
        y yVar = this.f94930b.f94937i;
        if (yVar != null) {
            yVar.a(str, str2);
        }
    }

    @Override // a12.y
    public void b(String str) {
        y yVar = this.f94930b.f94937i;
        if (yVar != null) {
            yVar.b(str);
        }
    }
}
