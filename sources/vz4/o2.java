package vz4;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.a6;
import com.tencent.mm.ui.chatting.viewitems.zi;
import tw4.g4;

/* loaded from: classes7.dex */
public abstract class o2 extends com.tencent.mm.ui.chatting.viewitems.a0 implements tz4.a, a6 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (layoutInflater == null) {
            return null;
        }
        if (view != null && view.getTag() != null) {
            return view;
        }
        if (I()) {
            View ziVar = new zi(layoutInflater, R.layout.f44673e03);
            Context context = layoutInflater.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            MvvmView mvvmViewZ = Z(context);
            j2 j2Var = new j2();
            j2Var.a(ziVar, mvvmViewZ);
            ziVar.setTag(j2Var);
            return ziVar;
        }
        View ziVar2 = new zi(layoutInflater, R.layout.dzq);
        Context context2 = layoutInflater.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        MvvmView mvvmViewZ2 = Z(context2);
        j2 j2Var2 = new j2();
        j2Var2.a(ziVar2, mvvmViewZ2);
        ziVar2.setTag(j2Var2);
        return ziVar2;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, i8 i8Var) {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, i8 i8Var) {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, i8 i8Var) {
        return true;
    }

    public abstract MvvmView Z(Context context);

    public void a0(com.tencent.mm.ui.chatting.viewitems.g0 holder, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    public abstract yw0.p b0(nx4.c cVar, i8 i8Var, String str);

    @Override // tz4.a
    public py4.c c(nx4.c ui6, i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new k2(ui6, msg, getClass());
    }

    @Override // tz4.a
    public void d(nx4.c ui6, i8 msg, String str, tz4.w0 uiBlock) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlock, "uiBlock");
        uiBlock.c(new l2(msg, ui6, this, b0(ui6, msg, str)));
        if (I()) {
            uiBlock.c(new m2(this, msg, ui6));
        }
        uiBlock.c(new n2(this, ui6, msg, str));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, nx4.c cVar, i8 i8Var, String str) {
        if (g0Var == null || cVar == null || i8Var == null) {
            return;
        }
        d(cVar, i8Var, str, new tz4.w0(new tz4.s0((j2) g0Var)));
    }
}
