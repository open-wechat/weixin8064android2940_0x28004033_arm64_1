package com.tencent.mm.plugin.finder.account.component;

import android.view.View;
import bv4.n0;
import c75.s0;
import dz0.w6;
import fk2.x1;
import oh5.f0;
import ph5.c1;
import pp2.f5;
import pp2.z8;
import wq4.b84;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f95998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar) {
        super(2);
        this.f95998d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        s0 holder = (s0) obj;
        n12.a item = (n12.a) obj2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        this.f95998d.getClass();
        q12.b bVar = item.f308193d;
        String str = bVar.field_username;
        boolean z16 = str == null || str.length() == 0;
        x1 x1Var = x1.f230685a;
        if (z16) {
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            x1.l(x1Var, itemView, "create_new_account", 8, 0, null, null, 56, null);
        } else {
            String str2 = bVar.field_username;
            b84 b84Var = (b84) bVar.D0().getCustom(27);
            if (b84Var == null || (string = b84Var.getString(0)) == null) {
                string = "";
            }
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            kr2 kr2VarB0 = z8VarKe.b0("finder_private_msg_entrance", str2);
            kr2 kr2VarB02 = z8VarKe.b0("AuthorProfileNotify", str2);
            int i16 = (kr2VarB0 != null && kr2VarB0.f403372d == 2 ? kr2VarB0.f403373e : 0) + (kr2VarB02 != null && kr2VarB02.f403372d == 2 ? kr2VarB02.f403373e : 0);
            View itemView2 = holder.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("finder_username", str2);
            lVarArr[1] = new oh5.l("is_red_dot", Integer.valueOf(i16 > 0 ? 1 : 0));
            lVarArr[2] = new oh5.l("wx_username", string);
            x1.l(x1Var, itemView2, "switch_avatar", 8, 0, c1.j(lVarArr), null, 40, null);
        }
        return f0.f319900a;
    }
}
