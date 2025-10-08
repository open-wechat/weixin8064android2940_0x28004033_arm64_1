package com.tencent.mm.ui.chatting.component;

import android.animation.ObjectAnimator;
import android.database.Cursor;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import dl.ql;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@ym.c(exportInterface = hx4.o0.class)
/* loaded from: classes7.dex */
public class u9 extends a implements hx4.o0 {

    /* renamed from: e */
    public View f188177e;

    /* renamed from: f */
    public RecyclerView f188178f;

    /* renamed from: g */
    public ImageView f188179g;

    /* renamed from: h */
    public ImageView f188180h;

    /* renamed from: i */
    public LinearLayoutManager f188181i;

    /* renamed from: m */
    public pa f188182m;

    /* renamed from: n */
    public final List f188183n = new ArrayList();

    /* renamed from: o */
    public final HashMap f188184o = new HashMap();

    /* renamed from: p */
    public ga f188185p = null;

    /* renamed from: q */
    public final ArrayList f188186q = new ArrayList();

    /* renamed from: r */
    public boolean f188187r = true;

    /* renamed from: s */
    public boolean f188188s = false;

    /* renamed from: t */
    public ObjectAnimator f188189t = null;

    /* renamed from: u */
    public ObjectAnimator f188190u = null;

    /* renamed from: v */
    public final IListener f188191v;

    /* renamed from: w */
    public final ha f188192w;

    public u9() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f188191v = new IListener<NotifyGroupTodoEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.GroupTodoComponent$1
            {
                this.__eventId = 1864745998;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int iJ0;
                NotifyGroupTodoEvent notifyGroupTodoEvent = (NotifyGroupTodoEvent) iEvent;
                u9 u9Var = this.f186920d;
                u9Var.f186947d.Y();
                if (notifyGroupTodoEvent != null) {
                    ql qlVar = notifyGroupTodoEvent.f51891g;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "NotifyGroupTodoEvent %s %s %s", qlVar.f213925b, qlVar.f213926c, Integer.valueOf(qlVar.f213924a));
                    if (com.tencent.mm.sdk.platformtools.x8.D0(u9Var.f186947d.v(), qlVar.f213925b)) {
                        if (qlVar.f213924a != 3) {
                            ArrayList arrayList = u9Var.f188186q;
                            if (arrayList.size() > 0) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    qa qaVar = (qa) it.next();
                                    if (qaVar.f188005b == 1) {
                                        u9Var.k0(qaVar.f188004a);
                                        u9Var.f188182m.notifyItemRangeChanged(0, qaVar.f188006c);
                                    }
                                }
                                arrayList.clear();
                            }
                        }
                        rm.c cVarG0 = ((nm.j) bv4.n0.c(nm.j.class)).fa().G0(qlVar.f213925b, qlVar.f213926c);
                        int i16 = qlVar.f213924a;
                        if (i16 == 0) {
                            u9Var.i0(cVarG0, false);
                        } else if (i16 == 1) {
                            String str = qlVar.f213926c;
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && (iJ0 = u9Var.j0((rm.c) u9Var.f188184o.remove(str))) != -1) {
                                u9Var.f188182m.notifyItemRemoved(iJ0);
                            }
                        } else if (i16 == 2) {
                            u9Var.i0(cVarG0, false);
                        } else if (i16 == 3) {
                            u9Var.i0(cVarG0, true);
                        }
                        u9Var.l0();
                    }
                }
                return false;
            }
        };
        this.f188192w = new fa(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (com.tencent.mm.storage.d3.A4(this.f186947d.v())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "onPause", null);
            this.f188191v.dead();
            View view = this.f188177e;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "onPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "onPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(this.f186947d.v());
            if (p3VarP != null && p3VarP.Q0() == 1) {
                p3VarP.K1(0);
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).a0(p3VarP, p3VarP.l1(), false, true);
            }
        }
        this.f188188s = false;
    }

    public final void i0(rm.c cVar, boolean z16) {
        if (km.j0.e(cVar)) {
            if (((ArrayList) this.f188183n).contains(cVar)) {
                if (z16) {
                    if (((ArrayList) this.f188183n).indexOf(cVar) != -1) {
                        this.f188186q.add(new qa(cVar, 1, 0, ((ArrayList) this.f188183n).indexOf(cVar) + 1));
                        return;
                    }
                    return;
                } else {
                    int iK0 = k0(cVar);
                    if (iK0 != -1) {
                        this.f188182m.notifyItemRangeChanged(0, iK0 + 1);
                        return;
                    }
                    return;
                }
            }
            if (cVar != null) {
                ((ArrayList) this.f188183n).add(0, cVar);
                this.f188184o.put(cVar.field_todoid, cVar);
                this.f188182m.notifyItemInserted(0);
            }
            if (((ArrayList) this.f188183n).size() > 20) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                z9 z9Var = new z9(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(z9Var, 300L, false);
            }
        }
    }

    public final int j0(rm.c cVar) {
        if (cVar == null) {
            return -1;
        }
        List list = this.f188183n;
        if (!((ArrayList) list).contains(cVar)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.GroupTodoComponent", "removeTodoItemList todo no exist???", null);
            return -1;
        }
        int iIndexOf = ((ArrayList) list).indexOf(cVar);
        ((ArrayList) list).remove(cVar);
        this.f188184o.remove(cVar.field_todoid);
        return iIndexOf;
    }

    public final int k0(rm.c cVar) {
        if (cVar == null) {
            return -1;
        }
        List list = this.f188183n;
        if (!((ArrayList) list).contains(cVar)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.GroupTodoComponent", "updateItem todo no exist???", null);
            return -1;
        }
        int iIndexOf = ((ArrayList) list).indexOf(cVar);
        ((ArrayList) list).remove(iIndexOf);
        ((ArrayList) list).add(0, cVar);
        this.f188184o.put(cVar.field_todoid, cVar);
        return iIndexOf;
    }

    public final void l0() {
        View view;
        View view2;
        if (this.f188177e != null) {
            if (((ArrayList) this.f188183n).size() == 0) {
                View view3 = this.f188177e;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ga gaVar = this.f188185p;
                if (gaVar == null || (view2 = ((com.tencent.mm.pluginsdk.ui.chat.i1) gaVar).f180046a.f179753s) == null) {
                    return;
                }
                view2.setBackgroundResource(R.drawable.c7z);
                return;
            }
            if (this.f188187r) {
                View view4 = this.f188177e;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ga gaVar2 = this.f188185p;
                if (gaVar2 == null || (view = ((com.tencent.mm.pluginsdk.ui.chat.i1) gaVar2).f180046a.f179753s) == null) {
                    return;
                }
                view.setBackgroundResource(R.drawable.c80);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        ArrayList arrayList = this.f188186q;
        if (arrayList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "saveOperationList:%s", Integer.valueOf(arrayList.size()));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qa qaVar = (qa) it.next();
                if (qaVar.f188005b == 1) {
                    k0(qaVar.f188004a);
                    this.f188182m.notifyItemRangeChanged(0, qaVar.f188006c);
                }
            }
            arrayList.clear();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "onChattingEnterAnimStart: user %s hashCode:%s", this.f186947d.v(), Integer.valueOf(hashCode()));
        if (this.f188177e == null) {
            long jC = nt0.kc.c();
            View viewC = this.f186947d.c(R.id.bl_);
            this.f188177e = viewC;
            this.f188178f = (RecyclerView) viewC.findViewById(R.id.oel);
            this.f188179g = (ImageView) this.f188177e.findViewById(R.id.oeg);
            this.f188180h = (ImageView) this.f188177e.findViewById(R.id.oek);
            this.f188178f.f(new v9(this));
            WxLinearLayoutManager wxLinearLayoutManager = new WxLinearLayoutManager(this.f186947d.g());
            this.f188181i = wxLinearLayoutManager;
            wxLinearLayoutManager.Q(0);
            this.f188178f.setLayoutManager(this.f188181i);
            pa paVar = new pa(this.f186947d.g(), this.f188183n, this.f188192w);
            this.f188182m = paVar;
            this.f188178f.setAdapter(paVar);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "constructor interTime:%s", Long.valueOf(nt0.kc.c() - jC));
        }
        this.f188188s = true;
        long jC2 = nt0.kc.c();
        ((ArrayList) this.f188183n).clear();
        this.f188184o.clear();
        if (this.f188188s) {
            Collections.sort(this.f188183n, new y9(this));
            this.f188182m.notifyDataSetChanged();
            l0();
        }
        View view = this.f188177e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/component/GroupTodoComponent", "onResume", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (com.tencent.mm.storage.d3.A4(this.f186947d.v())) {
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.ui.chatting.component.u9$$a
                @Override // java.lang.Runnable
                public final void run() {
                    final u9 u9Var = this.f188193d;
                    final String strV = u9Var.f186947d.v();
                    rm.e eVarFa = ((nm.j) bv4.n0.c(nm.j.class)).fa();
                    eVarFa.getClass();
                    final ArrayList arrayList2 = new ArrayList();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
                        long jC3 = nt0.kc.c();
                        Cursor cursorL = eVarFa.f346924d.l("GroupTodo", rm.c.T.f264827c, "roomname=? and createtime>=? AND state IN (0,1)", new String[]{strV, (jC3 - rm.e.f346921e.longValue()) + ""}, null, null, "updatetime DESC limit 20");
                        if (cursorL != null) {
                            while (cursorL.moveToNext()) {
                                try {
                                    rm.c cVar = new rm.c();
                                    cVar.convertFrom(cursorL);
                                    arrayList2.add(cVar);
                                } finally {
                                    cursorL.close();
                                }
                            }
                        }
                    }
                    ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.component.u9$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            String str;
                            u9 u9Var2 = u9Var;
                            if (u9Var2.f188188s && (str = strV) != null && str.equals(u9Var2.f186947d.v())) {
                                u9Var2.f188191v.alive();
                                List list = u9Var2.f188183n;
                                List<rm.c> list2 = arrayList2;
                                if (list2 != null) {
                                    for (rm.c cVar2 : list2) {
                                        ((ArrayList) list).add(cVar2);
                                        u9Var2.f188184o.put(cVar2.field_todoid, cVar2);
                                    }
                                }
                                if (u9Var2.f188188s) {
                                    Collections.sort(list, new y9(u9Var2));
                                    u9Var2.f188182m.notifyDataSetChanged();
                                    u9Var2.l0();
                                }
                            }
                        }
                    });
                }
            });
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomTodo.GroupTodoComponent", "onResume chatroomUsername:%s interTime:%s size:%s", this.f186947d.v(), Long.valueOf(nt0.kc.c() - jC2), Integer.valueOf(((ArrayList) this.f188183n).size()));
    }
}
