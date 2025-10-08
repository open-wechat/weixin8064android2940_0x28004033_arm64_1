package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f100589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f100590f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f100591g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(sf2.y0 y0Var, b7 b7Var, boolean z16, int i16) {
        super(1);
        this.f100588d = y0Var;
        this.f100589e = b7Var;
        this.f100590f = z16;
        this.f100591g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strB;
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("loadMoreLevel2Comments before lastBuffer ");
        sf2.y0 y0Var = this.f100588d;
        if (y0Var.f355659d.D0().getLastBuffer() == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g lastBuffer = y0Var.f355659d.D0().getLastBuffer();
            strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.g() : null);
        }
        sb6.append(strB);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        boolean z16 = this.f100590f;
        int i16 = this.f100591g;
        b7 b7Var = this.f100589e;
        b7Var.getClass();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        Context context = b7Var.f100473d;
        f3Var.fa(context, finderItem);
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
        ld0 ld0Var = y0Var.f355659d;
        com.tencent.mm.protobuf.g lastBuffer2 = ld0Var.D0().getLastBuffer();
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        new g32.z3(id6, objectNonceId, i16, i17, userName, lastBuffer2, ld0Var, 0L, z16, jzVar != null ? jzVar.J3() : null, 1, b7Var.k0(), b7Var.o0(), 0, 8320, null).j().i(new d4(y0Var, b7Var)).s(new e4(b7Var, y0Var, z16, task)).m((MMActivity) context);
        return oh5.f0.f319900a;
    }
}
