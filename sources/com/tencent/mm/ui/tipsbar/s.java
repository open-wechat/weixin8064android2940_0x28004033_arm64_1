package com.tencent.mm.ui.tipsbar;

import bv4.n0;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import java.util.Map;
import ph5.c1;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class s {
    public static final Map a(nx4.p pVar) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String str = pVar.f315289a;
        e2 e2VarG0 = f2VarA.G0(str);
        boolean zB = kotlin.jvm.internal.o.b(e2VarG0 != null ? e2VarG0.field_roomowner : null, tf1.a.a());
        boolean zO0 = e2VarG0 != null ? e2VarG0.O0(tf1.a.a()) : false;
        int i16 = 3;
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("group_chat_room_uv", Integer.valueOf(((hw.a) ((iw.i) n0.c(iw.i.class))).aa(str)));
        lVarArr[1] = new oh5.l("group_chat_name", str);
        if (zB) {
            i16 = 1;
        } else if (zO0) {
            i16 = 2;
        }
        lVarArr[2] = new oh5.l("group_user_role", Integer.valueOf(i16));
        return c1.j(lVarArr);
    }
}
