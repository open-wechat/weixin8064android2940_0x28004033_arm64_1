package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.e f115092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f115093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f115094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f115095g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f115096h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ug2.e eVar, int i16, sf2.j5 j5Var, androidx.recyclerview.widget.c2 c2Var, int i17) {
        super(0);
        this.f115092d = eVar;
        this.f115093e = i16;
        this.f115094f = j5Var;
        this.f115095g = c2Var;
        this.f115096h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        ug2.e eVar = this.f115092d;
        ArrayList arrayList = eVar.f372840e;
        int i16 = this.f115093e;
        if (kotlin.jvm.internal.o.b((sf2.j5) ph5.n0.Y(arrayList, i16), this.f115094f)) {
            eVar.f372840e.remove(i16);
            this.f115095g.notifyItemRemoved(this.f115096h);
        }
        return oh5.f0.f319900a;
    }
}
