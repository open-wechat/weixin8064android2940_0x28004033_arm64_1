package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.j0 f114783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f114784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f114785f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f114786g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f114787h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(ug2.j0 j0Var, int i16, sf2.j5 j5Var, androidx.recyclerview.widget.c2 c2Var, int i17) {
        super(0);
        this.f114783d = j0Var;
        this.f114784e = i16;
        this.f114785f = j5Var;
        this.f114786g = c2Var;
        this.f114787h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        ug2.j0 j0Var = this.f114783d;
        ArrayList arrayList = j0Var.f372856e;
        int i16 = this.f114784e;
        if (kotlin.jvm.internal.o.b(this.f114785f, (sf2.j5) ph5.n0.Y(arrayList, i16))) {
            j0Var.f372856e.remove(i16);
            this.f114786g.notifyItemRemoved(this.f114787h);
        }
        return oh5.f0.f319900a;
    }
}
