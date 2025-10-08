package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class f5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(b7 b7Var) {
        super(1);
        this.f100843d = b7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("preloadNextPage before lastBuffer ");
        if (this.f100843d.f100490s == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g gVar = this.f100843d.f100490s;
            strB = com.tencent.mm.sdk.platformtools.z2.b(gVar != null ? gVar.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        Context context = this.f100843d.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        b7 b7Var = this.f100843d;
        b7Var.getClass();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context2 = b7Var.f100473d;
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        f3Var.fa(context2, finderItem);
        FinderItem finderItem2 = b7Var.f100478i;
        if (finderItem2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        long id6 = finderItem2.getId();
        FinderItem finderItem3 = b7Var.f100478i;
        if (finderItem3 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String objectNonceId = finderItem3.getObjectNonceId();
        int i17 = b7Var.f100481n;
        FinderItem finderItem4 = b7Var.f100478i;
        if (finderItem4 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        String userName = finderItem4.getUserName();
        com.tencent.mm.protobuf.g gVar2 = b7Var.f100490s;
        Context context3 = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context3, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = context3 instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context3).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        ma5.g gVarJ = new g32.z3(id6, objectNonceId, i16, i17, userName, gVar2, null, 0L, false, jzVar2 != null ? jzVar2.J3() : null, 1, b7Var.k0(), b7Var.o0(), 0, 8640, null).j();
        ma5.g gVarS = gVarJ.i(new d5(b7Var, gVarJ, task)).s(new e5(b7Var, task));
        Context context4 = b7Var.f100473d;
        kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarS.m((MMActivity) context4);
        return oh5.f0.f319900a;
    }
}
