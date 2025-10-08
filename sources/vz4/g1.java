package vz4;

import android.content.Context;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import tw4.g4;

/* loaded from: classes7.dex */
public class g1 extends o2 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f387660s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // vz4.o2, com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        if (menuItem == null || cVar == null || i8Var == null) {
            return false;
        }
        return o1.c(p1.f387732a, menuItem, cVar, i8Var);
    }

    @Override // vz4.o2, com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var) {
        nx4.c cVar;
        if (g4Var == null || view == null || i8Var == null || (cVar = this.f387660s) == null) {
            return false;
        }
        return o1.b(p1.f387732a, g4Var, view, contextMenuInfo, i8Var, cVar);
    }

    @Override // vz4.o2
    public MvvmView Z(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = yw0.r.f440067n1;
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        MvvmView mvvmViewB = ((xz4.a) ((yw0.t) ((yw0.r) mVarC)).aa()).b(context);
        mvvmViewB.setBackgroundResource(R.drawable.bzq);
        mvvmViewB.setForeground(context.getResources().getDrawable(R.drawable.f37948lu));
        mvvmViewB.setPadding(is4.a.b(context, 5), 0, 0, 0);
        return mvvmViewB;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, i8 i8Var) {
    }

    @Override // vz4.o2
    public void a0(com.tencent.mm.ui.chatting.viewitems.g0 holder, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f387660s = ui6;
        qn4.c cVar = new qn4.c();
        String strX1 = msg.X1();
        boolean z16 = x8.f182599a;
        if (strX1 == null) {
            strX1 = "";
        }
        cVar.fromXml(strX1);
        pz4.l.a(str, ui6, msg, cVar);
    }

    @Override // vz4.o2
    public yw0.p b0(nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return o1.a(p1.f387732a, ui6, msg);
    }
}
