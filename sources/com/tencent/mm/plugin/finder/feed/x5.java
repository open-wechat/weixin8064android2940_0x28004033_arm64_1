package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;
import wq4.f14;
import wq4.ft0;
import wq4.n04;

/* loaded from: classes2.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(b7 b7Var) {
        super(1);
        this.f105188d = b7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n04 info = (n04) obj;
        kotlin.jvm.internal.o.g(info, "info");
        b7 b7Var = this.f105188d;
        Context context = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        fk2.p0.f230542b = jzVar != null ? jzVar.f126832o : null;
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa paVar = (dz0.pa) mVarC;
        Context context2 = b7Var.f100473d;
        f14 f14Var = new f14();
        ft0 ft0Var = (ft0) info.getCustom(2);
        f14Var.set(1, ft0Var != null ? (FinderJumpInfo) ft0Var.getCustom(2) : null);
        f14Var.set(4, 1);
        dz0.pa.Mf(paVar, context2, f14Var, null, null, 8, null);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        Context context3 = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context3, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a((AppCompatActivity) context3).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
        ft0 ft0Var2 = (ft0) info.getCustom(2);
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        FinderObject feedObject = finderItem.getFeedObject();
        z2 z2Var = b7Var.f100498w;
        f3Var.xf(al2VarJ3, true, ft0Var2, feedObject, z2Var != null ? z2Var.f105355a : null, z2Var != null ? Long.valueOf(z2Var.f105356b) : null);
        return oh5.f0.f319900a;
    }
}
