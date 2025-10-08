package com.tencent.mm.ui.chatting.component;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class ca implements km.i0 {

    /* renamed from: a */
    public final /* synthetic */ da f187170a;

    public ca(da daVar) {
        this.f187170a = daVar;
    }

    @Override // km.i0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "handleTodoLongClickImp addtodo", null);
    }

    @Override // km.i0
    public void b() {
        Pair pair;
        da daVar = this.f187170a;
        rm.c cVar = daVar.f187258d;
        rm.c cVarG0 = ((nm.j) bv4.n0.c(nm.j.class)).fa().G0(cVar.field_roomname, cVar.field_todoid);
        if (cVarG0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.RoomTodoHelp", "recallTodoByTodoBarMenu stoTodo no exist", null);
            pair = new Pair(Boolean.FALSE, cVar.field_todoid);
        } else {
            Iterator it = ((ArrayList) cVarG0.S).iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(cVar.field_roomname, ((Long) it.next()).longValue());
                i8VarH2.q3("");
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
            }
            ((nm.j) bv4.n0.c(nm.j.class)).sa().a(cVar.field_roomname, 1, km.j0.b(cVarG0));
            boolean zI = km.j0.i(cVarG0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.RoomTodoHelp", "recallTodoByTodoBarMenu todoId:%s result:%s", cVar.field_todoid, Boolean.valueOf(zI));
            pair = new Pair(Boolean.valueOf(zI), cVar.field_todoid);
        }
        if (((Boolean) pair.first).booleanValue()) {
            daVar.f187260f.f187376a.j0(daVar.f187258d);
            daVar.f187260f.f187376a.f188182m.notifyItemRemoved(daVar.f187259e);
            daVar.f187260f.f187376a.l0();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "handleTodoLongClickImp recall result:%s", pair);
    }
}
