package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f101486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f101487f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f101488g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(b7 b7Var, sf2.y0 y0Var, di5.a aVar, di5.a aVar2) {
        super(0);
        this.f101485d = b7Var;
        this.f101486e = y0Var;
        this.f101487f = aVar;
        this.f101488g = aVar2;
    }

    @Override // di5.a
    public Object invoke() {
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        b7 b7Var = this.f101485d;
        Context context = b7Var.f100473d;
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        f3Var.fa(context, finderItem);
        Context context2 = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context2, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context2 instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        sf2.y0 y0Var = this.f101486e;
        long jY0 = y0Var.f355659d.y0();
        long j16 = y0Var.f355659d.field_feedId;
        FinderItem finderItem2 = b7Var.f100478i;
        if (finderItem2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        ma5.g gVarJ = new g32.h(jY0, j16, finderItem2.getObjectNonceId(), b7Var.f100481n, al2VarJ3).j();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) context2);
        gVarJ.s(new l3(this.f101487f, this.f101488g));
        return oh5.f0.f319900a;
    }
}
